"""Check static student output against the trusted Week 13 library."""
import re
import sqlite3
from contextlib import closing
from pathlib import Path

from pages import parse, require, table, text

SEED = Path(__file__).resolve().parents[1] / "exercises/week13/library-5.sql"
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


def check_css(day, css):
    css = re.sub(r"/\*.*?\*/", "", css.lower(), flags=re.S)
    require(css.count("{") == css.count("}"), "Check CSS braces")
    base, _, media = css.partition("@media")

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
        require(re.match(r"\s*\(\s*max-width\s*:\s*600px\s*\)\s*\{", media),
                "Use @media (max-width: 600px)")
        rule(".cards", {"flex-direction": "column"}, media)


def check_page(day, doc, db):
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
            categories = db.execute("""SELECT c.name, COUNT(*), SUM(b.pages) FROM book b
                JOIN category c ON b.category_id=c.id GROUP BY c.id ORDER BY c.name""")
            expected.extend([[name, f"Ном: {n}", f"Нийт хуудас: {total}"]
                             for name, n, total in categories])
    else:
        rows = db.execute("""SELECT a.name, COUNT(*), SUM(b.pages), CAST(AVG(b.pages) AS INTEGER)
            FROM book b JOIN author a ON b.author_id=a.id GROUP BY a.id ORDER BY a.name""")
        expected = [[a, f"Ном: {n}", f"Нийт хуудас: {s}", f"Дундаж: {avg}"] for a, n, s, avg in rows]
    require(actual == expected, "Compare card headings, values and order with the query result")


def validate(day, files):
    sql_file, html_file, *keywords = TASKS[day]
    for name in FILES[day]:
        require(files[name].strip() and "TODO" not in files[name], f"Finish {name} and remove TODO")
    sql = compact(re.sub(r"--[^\n]*|/\*.*?\*/", "", files[sql_file], flags=re.S))
    for keyword in keywords:
        require(re.search(r"\b" + keyword + r"\b", sql), f"{sql_file}: check {keyword}")
    check_css(day, files["style.css"])
    with closing(sqlite3.connect(":memory:")) as db:
        db.executescript(SEED.read_text().replace("SERIAL", "INTEGER"))
        check_page(day, parse(files[html_file]), db)
    print("HTML, CSS and SQL keyword checks passed. Teacher reviews SQL results and layout.")
