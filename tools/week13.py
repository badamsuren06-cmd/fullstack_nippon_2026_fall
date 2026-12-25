"""Check static student output against the trusted Week 13 library.

Each student login has a placement in tools/students.json (tier a/b/c) and a
per-login seed in exercises/week13/seeds/. The seed and tier always come from
the base branch, never from the student's submission.
"""
import json
import re
import sqlite3
import sys
from contextlib import closing
from pathlib import Path

from pages import parse, require, table, text

ROOT = Path(__file__).resolve().parents[1]
SEED_DIR = ROOT / "exercises/week13/seeds"
ROSTER = json.loads((ROOT / "tools/students.json").read_text(encoding="utf8"))
TASKS = {
    "monday": ("library-4.sql", "catalog.html", "unique", "check"),
    "tuesday": ("joins.sql", "cards.html", "join", "left join"),
    "wednesday": ("aggregates.sql", "cards.html", "group by", "having"),
    "thursday": ("report.sql", "report.html", "group by", "having"),
    "friday": ("mismatch.sql", "report.html", "select", "is null"),
}
FILES = {day: (*task[:2], "style.css", "README.md") for day, task in TASKS.items()}


def compact(source):
    return " ".join(source.lower().split())


def media_spans(css):
    spans = []
    for match in re.finditer(r"@media([^{]*)\{", css):
        depth, index = 1, match.end()
        while index < len(css) and depth:
            depth += {"{": 1, "}": -1}.get(css[index], 0)
            index += 1
        if depth == 0:
            spans.append((match.group(1), css[match.end():index - 1], match.start(), index))
    return spans


def media_rules(css, width):
    return " ".join(body for condition, body, _, _ in media_spans(css)
                    if re.search(r"max-width\s*:\s*" + str(width) + r"px\b", condition))


def check_css(day, css, tier):
    css = re.sub(r"/\*.*?\*/", "", css.lower(), flags=re.S)
    require(css.count("{") == css.count("}"), "Check CSS braces")
    base = css
    for _, _, start, end in reversed(media_spans(css)):
        base = base[:start] + base[end:]

    def rule(selector, props, source=base):
        blocks = re.findall(re.escape(selector) + r"\s*\{([^{}]*)\}", source)
        values = {}
        for block in blocks:
            for decl in block.split(";"):
                key, sep, value = decl.partition(":")
                if sep:
                    values[key.strip()] = compact(value)
        for key, expected in props.items():
            require(values.get(key) and (not expected or values[key] == expected),
                    f"style.css: check {selector} / {key}")

    if day == "monday":
        rule(".borrowed", {"color": None})
        return
    rule(".card", {"padding": "16px"})
    if day != "tuesday":
        rule(".cards", {"display": "flex", "flex-wrap": "wrap", "gap": None})
    if day in ("thursday", "friday"):
        narrow = media_rules(css, 600)
        require(narrow, "Use @media (max-width: 600px)")
        rule(".cards", {"flex-direction": "column"}, narrow)
    if day == "thursday" and tier == "c":
        small = media_rules(css, 360)
        require(small, "Use @media (max-width: 360px)")
        rule(".card", {"padding": "8px"}, small)


def check_page(day, doc, db, tier):
    require(any(e.get("href") in ("style.css", "./style.css") and
                "stylesheet" in e.get("rel", "").lower().split() for e in doc.iter("link")),
            "Link style.css")
    if day == "monday":
        books = list(db.execute("SELECT title, year, borrowed FROM book WHERE year < 2010 ORDER BY year"))
        rows = table(doc, [[t, str(y)] for t, y, _ in books])
        for row, (title, _, borrowed) in zip(rows, books):
            require(("borrowed" in row.get("class", "").split()) == bool(borrowed),
                    f"Check borrowed row for {title}")
        return

    cards = [e for e in doc.iter("article") if "card" in e.get("class", "").split()]
    if day != "tuesday":
        groups = [[c for c in parent if c in cards] for parent in doc.iter()
                  if "cards" in parent.get("class", "").split()]
        expected_groups = [cards[:3], cards[3:]] if day == "wednesday" else [cards]
        require(groups == expected_groups, "Check .cards groups and direct children")
    actual = [[text(child) for child in card if child.tag in ("h3", "p")] for card in cards]
    if day in ("tuesday", "wednesday"):
        rows = db.execute("""SELECT b.title, a.name, c.name FROM book b
            JOIN author a ON b.author_id=a.id JOIN category c ON b.category_id=c.id
            WHERE b.borrowed ORDER BY b.title""")
        expected = [[t, f"Зохиолч: {a}", f"Ангилал: {c}"] for t, a, c in rows]
        if day == "wednesday":
            categories = db.execute("""SELECT c.name, COUNT(*), SUM(b.pages),
                CAST(AVG(b.pages) AS INTEGER) FROM book b
                JOIN category c ON b.category_id=c.id GROUP BY c.id ORDER BY c.name""")
            for name, n, total, avg in categories:
                card = [name, f"Ном: {n}", f"Нийт хуудас: {total}"]
                if tier == "c":
                    card.append(f"Дундаж: {avg}")
                expected.append(card)
    else:
        rows = db.execute("""SELECT a.name, COUNT(*), SUM(b.pages), CAST(AVG(b.pages) AS INTEGER)
            FROM book b JOIN author a ON b.author_id=a.id GROUP BY a.id ORDER BY a.name""")
        expected = [[a, f"Ном: {n}", f"Нийт хуудас: {s}", f"Дундаж: {avg}"] for a, n, s, avg in rows]
    require(actual == expected, "Compare card headings, values and order with the query result")
    if day == "tuesday" and tier == "c":
        section = next((e for e in doc.iter("section") if e.get("id") == "no-borrowed"), None)
        require(section is not None, "Add section id=no-borrowed")
        listing = next((e for e in section.iter("ul")), None)
        require(listing is not None, "Add a ul inside no-borrowed")
        found = [text(li) for li in listing if li.tag == "li"]
        expected_names = [name for (name,) in db.execute("""SELECT a.name FROM author a
            LEFT JOIN book b ON b.author_id=a.id AND b.borrowed
            GROUP BY a.id HAVING COUNT(b.id)=0 ORDER BY a.name""")]
        require(found == expected_names, "Compare no-borrowed authors with the LEFT JOIN result")


def check_extra(day, files, tier, sql):
    if tier != "c":
        return
    if day == "monday":
        require(re.search(r"check\s*\(\s*year\s+between\s+1900\s+and\s+2026\s*\)", sql),
                "library-4.sql: add CHECK (year BETWEEN 1900 AND 2026)")
    elif day == "wednesday":
        require(re.search(r"\bavg\b", sql), "aggregates.sql: check avg")
    elif day == "friday":
        require(re.search(r"\bbegin\b", sql) and re.search(r"\brollback\b", sql),
                "mismatch.sql: add a BEGIN / ROLLBACK transaction test")


def validate(day, files, author):
    require(author in ROSTER, f"Unknown student login: {author}")
    tier = ROSTER[author]["tier"]
    seed_path = ROOT / ROSTER[author]["seed"]
    sql_file, html_file, *keywords = TASKS[day]
    for name in FILES[day]:
        require(files[name].strip() and "TODO" not in files[name], f"Finish {name} and remove TODO")
    sql = compact(re.sub(r"--[^\n]*|/\*.*?\*/", "", files[sql_file], flags=re.S))
    for keyword in keywords:
        require(re.search(r"\b" + keyword + r"\b", sql), f"{sql_file}: check {keyword}")
    check_extra(day, files, tier, sql)
    check_css(day, files["style.css"], tier)
    with closing(sqlite3.connect(":memory:")) as db:
        db.executescript(seed_path.read_text(encoding="utf8").replace("SERIAL", "INTEGER"))
        try:
            check_page(day, parse(files[html_file]), db, tier)
        except ValueError as error:
            raise ValueError(f"{html_file}: {error}") from error
    print("HTML, CSS and SQL keyword checks passed. Teacher reviews SQL results and layout.")


if __name__ == "__main__":
    if len(sys.argv) != 3:
        sys.exit("Usage: python3 tools/week13.py <day> students/<login>/week13/<day>")
    day = sys.argv[1]
    folder = Path(sys.argv[2])
    parts = folder.as_posix().split("/")
    if day not in FILES or len(parts) != 4 or parts[0] != "students" or parts[2] != "week13":
        sys.exit("Usage: python3 tools/week13.py <day> students/<login>/week13/<day>")
    validate(day, {name: (folder / name).read_text(encoding="utf8") for name in FILES[day]},
             parts[1])
