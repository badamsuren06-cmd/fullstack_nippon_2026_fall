"""W12D02 result checks. Never execute submitted HTML or shell commands."""
from html.parser import HTMLParser
from pathlib import Path
import sqlite3
import sys

FILES = ("queries.sql", "catalog.html", "README.md")
SEED = Path(__file__).resolve().parents[1] / "exercises/week12/tuesday/library.sql"


class Catalog(HTMLParser):
    def __init__(self):
        super().__init__()
        self.stack = []
        self.names, self.headers, self.rows = [], [], []

    def handle_starttag(self, tag, attrs):
        if tag in ("ul", "li", "table", "thead", "tbody", "tr", "th", "td"):
            self.stack.append(tag)
            if tag in ("li", "th", "td"):
                self.value = ""
            if self.stack == ["table", "tbody", "tr"]:
                self.rows.append([])

    def handle_data(self, data):
        if self.stack and self.stack[-1] in ("li", "td", "th"):
            self.value += data

    def handle_endtag(self, tag):
        if tag not in ("ul", "li", "table", "thead", "tbody", "tr", "th", "td"):
            return
        if not self.stack or self.stack[-1] != tag:
            raise ValueError("Check the closing tag for " + tag)
        if self.stack == ["ul", "li"]:
            self.names.append(self.value.strip())
        elif self.stack == ["table", "thead", "tr", "th"]:
            self.headers.append(self.value.strip())
        elif self.stack == ["table", "tbody", "tr", "td"]:
            self.rows[-1].append(self.value.strip())
        self.stack.pop()


def validate(files):
    db = sqlite3.connect(":memory:")
    db.executescript(SEED.read_text(encoding="utf8").replace("SERIAL", "INTEGER"))
    names = sorted(row[0] for row in db.execute("SELECT name FROM author"))
    expected = sorted(
        ((title, year) for title, year in db.execute("SELECT title, year FROM book")
         if year is not None and year < 2010), key=lambda row: row[1]
    )
    allowed = {sqlite3.SQLITE_SELECT, sqlite3.SQLITE_READ}
    db.set_authorizer(lambda op, *_: sqlite3.SQLITE_OK if op in allowed else sqlite3.SQLITE_DENY)
    db.set_progress_handler(lambda: 1, 100000)
    try:
        rows = db.execute(files["queries.sql"]).fetchmany(len(expected) + 1)
    except sqlite3.Error as error:
        raise ValueError("Use one simple SELECT of title and year from book.") from error
    finally:
        db.close()
    if rows != expected:
        raise ValueError("Check the year boundary, NULL handling and ascending order.")
    page = Catalog()
    page.feed(files["catalog.html"])
    page.close()
    if page.stack or sorted(page.names) != names:
        raise ValueError("Check HTML closing tags and the four author list items.")
    if page.headers != ["Нэр", "Он"] or page.rows != [[t, str(y)] for t, y in expected]:
        raise ValueError("Check table headings and compare each tbody row with SQL.")
    if not files["README.md"].strip() or "TODO" in files["README.md"]:
        raise ValueError("Finish your README observations and remove TODO.")
    print("W12D02 checks passed")


if __name__ == "__main__":
    folder = Path(sys.argv[1])
    validate({name: (folder / name).read_text(encoding="utf8") for name in FILES})
