import sqlite3
import unittest
from contextlib import closing, redirect_stdout
from html import escape
from io import StringIO
from pathlib import Path

from week13 import FILES, ROSTER, check_css, validate

ROOT = Path(__file__).resolve().parents[1]
WEEK = ROOT / "exercises/week13"

CSS = (".card { padding: 16px; border: 1px solid #ccc; background: #fff; }\n"
       ".cards { display: flex; flex-wrap: wrap; gap: 1rem; }\n")
NARROW = "@media (max-width: 600px) {\n  .cards { flex-direction: column; }\n}\n"
SMALL = "@media (max-width: 360px) { .card { padding: 8px; } }\n"
MONDAY_CSS = ".borrowed { color: #b91c1c; }\n"


def seed_db(login):
    db = sqlite3.connect(":memory:")
    db.executescript((ROOT / ROSTER[login]["seed"]).read_text(encoding="utf8").replace("SERIAL", "INTEGER"))
    return db


def page(title, body):
    return ("<!DOCTYPE html>\n<html lang=\"mn\">\n<head>\n<meta charset=\"UTF-8\">\n"
            f"<title>{title}</title>\n<link rel=\"stylesheet\" href=\"style.css\">\n</head>\n"
            f"<body>\n<h1>{title}</h1>\n<main>\n{body}\n</main>\n</body>\n</html>\n")


def cards(items):
    blocks = []
    for card in items:
        head, *lines = card
        body = "".join(f"\n            <p>{escape(line)}</p>" for line in lines)
        blocks.append(f"        <article class=\"card\">\n            <h3>{escape(head)}</h3>{body}\n"
                      "        </article>")
    return "    <div class=\"cards\">\n" + "\n".join(blocks) + "\n    </div>"


def borrowed_cards(db):
    rows = db.execute("""SELECT b.title, a.name, c.name FROM book b
        JOIN author a ON b.author_id=a.id JOIN category c ON b.category_id=c.id
        WHERE b.borrowed ORDER BY b.title""")
    return [[t, f"Зохиолч: {a}", f"Ангилал: {c}"] for t, a, c in rows]


def category_cards(db, tier):
    rows = db.execute("""SELECT c.name, COUNT(*), SUM(b.pages), CAST(AVG(b.pages) AS INTEGER)
        FROM book b JOIN category c ON b.category_id=c.id GROUP BY c.id ORDER BY c.name""")
    cards = []
    for name, n, total, avg in rows:
        card = [name, f"Ном: {n}", f"Нийт хуудас: {total}"]
        if tier == "c":
            card.append(f"Дундаж: {avg}")
        cards.append(card)
    return cards


def author_cards(db):
    rows = db.execute("""SELECT a.name, COUNT(*), SUM(b.pages), CAST(AVG(b.pages) AS INTEGER)
        FROM book b JOIN author a ON b.author_id=a.id GROUP BY a.id ORDER BY a.name""")
    return [[a, f"Ном: {n}", f"Нийт хуудас: {s}", f"Дундаж: {avg}"] for a, n, s, avg in rows]


def monday_html(db):
    books = db.execute("SELECT title, year, borrowed FROM book WHERE year < 2010 ORDER BY year").fetchall()
    rows = "".join(
        f"<tr{' class=\"borrowed\"' if borrowed else ''}><td>{escape(title)}</td><td>{year}</td></tr>"
        for title, year, borrowed in books)
    body = ("    <table>\n        <thead><tr><th>Нэр</th><th>Он</th></tr></thead>\n"
            f"        <tbody>{rows}</tbody>\n    </table>")
    return page("Номын каталог", body)


def monday_sql(tier):
    book = ("CREATE TABLE book (\n    id INTEGER PRIMARY KEY,\n    title VARCHAR(200) NOT NULL,\n"
            + ("    year INTEGER CHECK (year BETWEEN 1900 AND 2026),\n" if tier == "c"
               else "    year INTEGER CHECK (year >= 1900),\n")
            + "    borrowed BOOLEAN NOT NULL DEFAULT FALSE\n);\n")
    return (book
            + "CREATE TABLE member (\n    id INTEGER PRIMARY KEY,\n    name VARCHAR(100) NOT NULL,\n"
              "    phone VARCHAR(20) UNIQUE\n);\n"
              "CREATE TABLE loan (\n    id INTEGER PRIMARY KEY,\n    member_id INTEGER NOT NULL REFERENCES member(id),\n"
              "    days INTEGER NOT NULL CHECK (days BETWEEN 1 AND 30)\n);\n")


def wednesday_sql(tier):
    average = ", CAST(AVG(b.pages) AS INTEGER)" if tier == "c" else ""
    return ("SELECT a.name, COUNT(*), SUM(b.pages)" + average + "\n"
            "FROM author a JOIN book b ON b.author_id = a.id\n"
            "GROUP BY a.id, a.name\n"
            "HAVING COUNT(*) > 0\n"
            "ORDER BY a.name;\n")


def friday_sql(tier):
    sql = ("SELECT id, title\nFROM book\n"
           "WHERE year IS NULL OR pages IS NULL OR category_id IS NULL;\n")
    if tier == "c":
        sql += "\nBEGIN;\nUPDATE book SET borrowed = borrowed WHERE id = 1;\nROLLBACK;\n"
    return sql


def submission(login, day, data_login=None):
    """A complete, valid submission for one login, built from the trusted seed."""
    source = data_login or login
    tier = ROSTER[login]["tier"]
    with closing(seed_db(source)) as db:
        if day == "monday":
            html, css = monday_html(db), MONDAY_CSS
            sql = monday_sql(tier)
        elif day == "tuesday":
            body = cards(borrowed_cards(db))
            if tier == "c":
                names = [name for (name,) in db.execute("""SELECT a.name FROM author a
                    LEFT JOIN book b ON b.author_id=a.id AND b.borrowed
                    GROUP BY a.id HAVING COUNT(b.id)=0 ORDER BY a.name""")]
                items = "".join(f"<li>{escape(name)}</li>" for name in names)
                body += f"\n    <section id=\"no-borrowed\">\n        <h2>Зээлгүй зохиолчид</h2>\n        <ul>{items}</ul>\n    </section>"
            html, css = page("Зээлэгдсэн номууд", body), CSS
            sql = ("SELECT b.title, a.name, c.name FROM book b\n"
                   "JOIN author a ON b.author_id = a.id\n"
                   "JOIN category c ON b.category_id = c.id\n"
                   "WHERE b.borrowed ORDER BY b.title;\n\n"
                   "SELECT a.name FROM author a\n"
                   "LEFT JOIN book b ON b.author_id = a.id AND b.borrowed\n"
                   "GROUP BY a.id, a.name HAVING COUNT(b.id) = 0 ORDER BY a.name;\n")
        elif day == "wednesday":
            body = cards(borrowed_cards(db)) + "\n" + cards(category_cards(db, tier))
            html, css = page("Зээлэгдсэн номууд ба ангилал", body), CSS
            sql = wednesday_sql(tier)
        elif day == "thursday":
            html = page("Номын сангийн тайлан", cards(author_cards(db)))
            css = CSS + NARROW + (SMALL if tier == "c" else "")
            sql = ("SELECT a.name, COUNT(*), SUM(b.pages), CAST(AVG(b.pages) AS INTEGER)\n"
                   "FROM author a JOIN book b ON b.author_id = a.id\n"
                   "GROUP BY a.id, a.name HAVING COUNT(*) > 0 ORDER BY a.name;\n")
        else:
            html = page("Номын сангийн тайлан", cards(author_cards(db)))
            css = CSS + NARROW
            sql = friday_sql(tier)
    names = {"monday": "library-4.sql", "tuesday": "joins.sql", "wednesday": "aggregates.sql",
             "thursday": "report.sql", "friday": "mismatch.sql"}
    return {names[day]: sql, html_name(day): html, "style.css": css,
            "README.md": "## Тайлбар\n\nТаамаглал, бодит үр дүн, тайлбараа энд бичсэн.\n"}


def html_name(day):
    return {"monday": "catalog.html", "tuesday": "cards.html", "wednesday": "cards.html",
            "thursday": "report.html", "friday": "report.html"}[day]


def quiet_validate(day, files, login):
    with redirect_stdout(StringIO()):
        validate(day, files, login)


class Roster(unittest.TestCase):
    def test_roster_matches_starters_and_seeds(self):
        self.assertEqual(set(ROSTER), {p.stem for p in (WEEK / "seeds").glob("*.sql")})
        for login, entry in ROSTER.items():
            self.assertIn(entry["tier"], ("a", "b", "c"))
            self.assertTrue((ROOT / entry["seed"]).is_file())
            self.assertEqual(entry["history"][-1]["week"], 13)
            for day, files in FILES.items():
                starter = WEEK / day / "starter"
                self.assertEqual({p.name for p in starter.iterdir() if p.is_dir()}, set(ROSTER))
                names = {p.name for p in (starter / login).iterdir()}
                self.assertIn("README.md", names)
                self.assertLessEqual(names, set(files) | {"style.css"})

    def test_seed_shape(self):
        for login, entry in ROSTER.items():
            with closing(seed_db(login)) as db:
                one = lambda query: list(db.execute(query))[0][0]
                self.assertEqual(one("SELECT COUNT(*) FROM author"), 4)
                self.assertEqual(one("SELECT COUNT(*) FROM category"), 4)
                self.assertEqual(one("SELECT COUNT(*) FROM book"), 10)
                self.assertEqual(one("SELECT COUNT(*) FROM book WHERE borrowed"), 3)
                self.assertEqual(one("SELECT COUNT(*) FROM book WHERE year < 2010"), 5)
                self.assertEqual(one("SELECT COUNT(DISTINCT category_id) FROM book WHERE category_id IS NOT NULL"), 3)
                self.assertEqual(one("SELECT COUNT(*) FROM category c WHERE NOT EXISTS"
                                     " (SELECT 1 FROM book b WHERE b.category_id=c.id)"), 1)
                self.assertGreaterEqual(one("SELECT COUNT(*) FROM (SELECT a.id FROM author a"
                                            " LEFT JOIN book b ON b.author_id=a.id AND b.borrowed"
                                            " GROUP BY a.id HAVING COUNT(b.id)=0)"), 1)
                self.assertEqual(one("SELECT COUNT(*) FROM book WHERE borrowed AND category_id IS NULL"), 0)

    def test_starters_follow_tier(self):
        for login, entry in ROSTER.items():
            tier = entry["tier"]
            for day in FILES:
                starter = WEEK / day / "starter" / login
                readme = (starter / "README.md").read_text(encoding="utf8")
                self.assertLessEqual({p.name for p in starter.iterdir()}, set(FILES[day]) | {"style.css"})
                if tier == "c":
                    self.assertIn("★", readme)
                elif tier == "a":
                    self.assertIn("Алхам 1", readme)
                    self.assertNotIn("TODO", readme)
                else:
                    self.assertIn("TODO", readme)

    def test_day_readmes(self):
        for day, files in FILES.items():
            text = (WEEK / day / "README.md").read_text(encoding="utf8")
            self.assertIn("starter/YOUR_LOGIN", text)
            self.assertIn(f"students/YOUR_LOGIN/week13/{day}/", text)
            self.assertIn(f"tools/week13.py {day}", text)
            self.assertNotIn("library-5", text)
            for name in files:
                self.assertIn(name, text)
        index = (WEEK / "README.md").read_text(encoding="utf8")
        self.assertIn("seeds/YOUR_LOGIN.sql", index)
        self.assertNotIn("library-5", index)
        for day in FILES:
            self.assertIn(f"exercises/week13/{day}/README.md", (ROOT / "README.md").read_text(encoding="utf8"))


class Submissions(unittest.TestCase):
    def test_every_login_and_day_passes(self):
        for login in ROSTER:
            for day in FILES:
                with self.subTest(login=login, day=day):
                    quiet_validate(day, submission(login, day), login)

    def test_tier_c_extras_required(self):
        for login, entry in ROSTER.items():
            if entry["tier"] != "c":
                continue
            with self.subTest(login=login, day="monday"):
                files = submission(login, "monday")
                files["library-4.sql"] = monday_sql("b")
                with self.assertRaises(ValueError):
                    validate("monday", files, login)
            with self.subTest(login=login, day="tuesday"):
                files = submission(login, "tuesday")
                with closing(seed_db(login)) as db:
                    files["cards.html"] = page("Зээлэгдсэн номууд", cards(borrowed_cards(db)))
                with self.assertRaises(ValueError):
                    validate("tuesday", files, login)
            with self.subTest(login=login, day="wednesday"):
                files = submission(login, "wednesday")
                files["aggregates.sql"] = wednesday_sql("b")
                with self.assertRaises(ValueError):
                    validate("wednesday", files, login)
                with closing(seed_db(login)) as db:
                    files = submission(login, "wednesday")
                    files["cards.html"] = page("Зээлэгдсэн номууд ба ангилал",
                                               cards(borrowed_cards(db)) + "\n" + cards(category_cards(db, "b")))
                with self.assertRaises(ValueError):
                    validate("wednesday", files, login)
            with self.subTest(login=login, day="thursday"):
                files = submission(login, "thursday")
                files["style.css"] = CSS + NARROW
                with self.assertRaises(ValueError):
                    validate("thursday", files, login)
            with self.subTest(login=login, day="friday"):
                files = submission(login, "friday")
                files["mismatch.sql"] = friday_sql("b")
                with self.assertRaises(ValueError):
                    validate("friday", files, login)

    def test_tier_a_and_b_extras_optional(self):
        for login, entry in ROSTER.items():
            if entry["tier"] == "c":
                continue
            for day in FILES:
                with self.subTest(login=login, day=day):
                    quiet_validate(day, submission(login, day), login)

    def test_other_students_seed_fails(self):
        for first, second in (("bayaraaaa", "bilguundelger"), ("bayartsetseg0529", "kingismuc"),
                              ("badamsuren06-cmd", "tsmungunkhulug")):
            self.assertEqual(ROSTER[first]["tier"], ROSTER[second]["tier"])
            for day in ("monday", "tuesday", "wednesday", "thursday", "friday"):
                with self.subTest(first=first, second=second, day=day):
                    with self.assertRaises(ValueError):
                        validate(day, submission(second, day, data_login=first), second)

    def test_wrong_values_and_incomplete_files(self):
        login = "kingismuc"
        files = submission(login, "tuesday")
        with closing(seed_db(login)) as db:
            wrong = [card[:] for card in borrowed_cards(db)]
        wrong[0][0] = "Буруу ном"
        files["cards.html"] = page("Зээлэгдсэн номууд", cards(wrong))
        with self.assertRaises(ValueError):
            validate("tuesday", files, login)
        files = submission(login, "wednesday")
        files["aggregates.sql"] = "SELECT a.name FROM author a;"
        with self.assertRaises(ValueError):
            validate("wednesday", files, login)
        files = submission(login, "wednesday")
        files["README.md"] = "TODO — тайлбар бичих"
        with self.assertRaises(ValueError):
            validate("wednesday", files, login)
        with self.assertRaises(ValueError):
            validate("wednesday", submission(login, "wednesday"), "unknown-login")

    def test_css_media_order(self):
        check_css("thursday", CSS + NARROW, "a")
        check_css("thursday", CSS + SMALL + NARROW, "c")
        with self.assertRaises(ValueError):
            check_css("thursday", CSS + NARROW, "c")
        with self.assertRaises(ValueError):
            check_css("thursday", CSS, "a")
        with self.assertRaises(ValueError):
            check_css("wednesday", CSS.replace("wrap: wrap", "wrap: nowrap"), "a")
        check_css("friday", "@media (max-width: 600px) { .cards { flex-direction: column; } }\n" + CSS, "a")


if __name__ == "__main__":
    unittest.main()
