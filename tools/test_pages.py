import unittest

from pages import day_from_folder, form, link, parse, table


class MarkupTests(unittest.TestCase):
    def page(self, content):
        return parse('<!doctype html><title>Test</title><h1>Test</h1>' + content)

    def test_field(self):
        field = '<form><label for="x">X</label><input id="x" name="q"><button>Go</button></form>'
        form(self.page(field), {"q": None})
        for bad in (field.replace('for="x"', 'for="y"'), field.replace('<form>', '<form method="post">')):
            with self.assertRaises(ValueError):
                form(self.page(bad), {"q": None})

    def test_table(self):
        doc = self.page('<table><thead><tr><th>Нэр</th><th>Он</th></tr></thead>'
                        '<tbody><tr><td>A</td><td>2000</td></tr></tbody></table>')
        table(doc, [["A", "2000"]])
        with self.assertRaises(ValueError):
            table(doc, [["A", "2001"]])

    def test_day_from_folder(self):
        self.assertEqual(day_from_folder("students/bayaraaaa/week12/wednesday"), "wednesday")
        self.assertEqual(day_from_folder("students/x/week12/thursday/"), "thursday")
        for bad in ("students/x/week12/monday", "students/x/week12/tuesday", "notaday"):
            with self.assertRaises(SystemExit):
                day_from_folder(bad)

    def test_comments_are_ignored(self):
        doc = self.page('<!-- -- name |\n -- ---+ --><table><thead><tr><th>Нэр</th><th>Он</th></tr></thead>'
                        '<tbody><tr><td>A</td><td>2000</td></tr></tbody></table>')
        table(doc, [["A", "2000"]])
        with self.assertRaises(ValueError):
            self.page('<!-- unclosed comment')

    def test_links_and_ids(self):
        doc = self.page('<a href="./a.html">A</a>')
        link(doc, "a.html")
        with self.assertRaises(ValueError):
            link(doc, "b.html")
        with self.assertRaises(ValueError):
            self.page('<p id="a">A</p><p id="a">B</p>')
