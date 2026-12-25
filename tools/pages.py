"""Check submitted markup as data. Only the trusted course seed is run."""
import re
import sqlite3
import sys
from contextlib import closing
from pathlib import Path

try:
    import html5lib
except ImportError:
    raise SystemExit("Install html5lib first: python3 -m pip install html5lib")

SEED = Path(__file__).resolve().parents[1] / "exercises/week12/library-3.sql"
FILES = {
    "wednesday": ("catalog.html", "book-5.html", "return-book.sql", "README.md"),
    "thursday": ("catalog.html", "book-5.html", "member-form.html", "search.html", "search.sql", "README.md"),
    "friday": ("catalog.html", "book-5.html", "search.html", "join.sql", "README.md"),
}


def require(ok, message):
    if not ok:
        raise ValueError(message)


def text(node):
    return " ".join("".join(node.itertext()).split())


def parse(source):
    source = re.sub(r"<!--.*?-->", "", source, flags=re.S)
    parser = html5lib.HTMLParser(namespaceHTMLElements=False)
    doc = parser.parse(source)
    if parser.errors:
        pos, error, _ = parser.errors[0]
        raise ValueError(f"HTML {pos}: {error}")
    ids = [e.get("id") for e in doc.iter() if "id" in e.attrib]
    require(len(ids) == len(set(ids)), "Duplicate id")
    for tag in ("title", "h1"):
        require(any(text(e) for e in doc.iter(tag)), f"Missing {tag}")
    return doc


def link(doc, dest, title=None):
    require(any(a.get("href") in (dest, "./" + dest) and text(a)
                and (title is None or text(a) == title) for a in doc.iter("a")),
            f"Check link to {dest}")


def table(doc, expected):
    for element in doc.iter("table"):
        headers = [text(e) for e in element.findall("./thead/tr/th")]
        rows = element.findall("./tbody/tr")
        values = [[text(c) for c in row.findall("td")] for row in rows]
        if headers == ["Нэр", "Он"] and values == expected:
            return rows
    raise ValueError("Check Нэр / Он, tbody values and ascending year order")


def form(doc, fields):
    forms = list(doc.iter("form"))
    require(len(forms) == 1, "Expected one form")
    node = forms[0]
    require(node.get("method", "get").lower() == "get" and not node.get("action"),
            "Use GET on this page")
    require(any(b.get("type", "submit").lower() == "submit" and "disabled" not in b.attrib
                for b in node.iter("button")), "Missing submit button")
    for name, choices in fields.items():
        controls = [e for e in node.iter() if e.get("name") == name]
        require(len(controls) == 1, f"Check name={name}")
        field = controls[0]
        require(field.get("id") and "disabled" not in field.attrib and
                any(e.get("for") == field.get("id") and text(e) for e in doc.iter("label")),
                f"Check label for {name}")
        if choices is None:
            require(field.tag == "input" and field.get("type", "text").lower() == "text",
                    f"Expected text input for {name}")
        else:
            options = [(o.get("value"), text(o)) for o in field.iter("option")]
            require(field.tag == "select" and options == choices,
                    f"Check {name} option labels, values and order")


def validate(day, files):
    for name in FILES[day]:
        if not name.endswith(".html"):
            require(files[name].strip() and "TODO" not in files[name], f"Complete {name}")
    with closing(sqlite3.connect(":memory:")) as db:
        db.executescript(SEED.read_text().replace("SERIAL", "INTEGER"))
        authors = list(db.execute("SELECT CAST(id AS TEXT), name FROM author ORDER BY id"))
        def books(condition):
            return [list(row) for row in db.execute(
                "SELECT title, CAST(year AS TEXT) FROM book WHERE " + condition + " ORDER BY book.year")]
        catalog = books("year < 2010")
        search = books("title LIKE 'Цагаан%' AND author_id=1")
    for name in FILES[day]:
        if not name.endswith(".html"):
            continue
        try:
            doc = parse(files[name])
            if name == "catalog.html":
                rows = table(doc, catalog)
                require(any(sorted(text(li) for li in ul.findall("li")) ==
                            sorted(a for _, a in authors) for ul in doc.iter("ul")), "Check author list")
                link(rows[0].findall("td")[0], "book-5.html", "Хөх тэнгэр")
                if day != "wednesday":
                    link(doc, "search.html")
            elif name == "book-5.html":
                link(doc, "catalog.html")
                require(any(text(h) == "Хөх тэнгэр" for h in doc.iter("h1")), "Check book title")
                pairs = {(text(a), text(b)) for dl in doc.iter("dl")
                         for a, b in zip(dl, list(dl)[1:]) if a.tag == "dt" and b.tag == "dd"}
                require({("Зохиолч", "Номин"), ("Он", "1987"), ("Төлөв", "Зээлэгдсэн")} <= pairs,
                        "Check dt/dd against book 5 in the original seed")
                if day == "friday":
                    link(doc, "search.html")
            elif name == "member-form.html":
                form(doc, {"name": None, "phone": None})
            else:
                link(doc, "catalog.html")
                if day == "friday":
                    link(doc, "book-5.html")
                form(doc, {"title": None, "author": [("", "Бүгд")] + authors,
                           "status": [("", "Бүгд"), ("available", "Байгаа"), ("borrowed", "Зээлэгдсэн")]})
                table(doc, search)
        except ValueError as error:
            raise ValueError(f"{name}: {error}") from error
    print(day, "HTML checks passed. SQL and observations require instructor review.")


USAGE = "Usage: python3 tools/pages.py students/<login>/week12/<day>"


def day_from_folder(folder):
    day = Path(folder).name.lower()
    if day not in FILES:
        sys.exit(USAGE)
    return day


if __name__ == "__main__":
    if len(sys.argv) == 2:
        day, folder = day_from_folder(sys.argv[1]), Path(sys.argv[1])
    elif len(sys.argv) == 3 and sys.argv[1] in FILES:
        day, folder = sys.argv[1], Path(sys.argv[2])
    else:
        sys.exit(USAGE)
    validate(day, {name: (folder / name).read_text(encoding="utf8") for name in FILES[day]})
