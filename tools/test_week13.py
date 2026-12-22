import unittest
from pathlib import Path

from week13 import FILES, check_css


class DailyExercises(unittest.TestCase):
    def test_starters(self):
        root = Path(__file__).resolve().parents[1]
        index = (root / "README.md").read_text()
        for day, files in FILES.items():
            folder = root / "exercises/week13" / day
            self.assertIn(f"exercises/week13/{day}/README.md", index)
            instructions = (folder / "README.md").read_text()
            self.assertIn(f"students/YOUR_LOGIN/week13/{day}/", instructions)
            for name in files:
                self.assertIn(name, instructions)
            self.assertLessEqual({p.name for p in (folder / "starter").iterdir()}, set(files))

    def test_layout_progression(self):
        css = ".card {padding: 16px} .cards {display: flex; flex-wrap: wrap; gap: 1rem}"
        check_css("wednesday", css)
        with self.assertRaises(ValueError):
            check_css("thursday", css)
        check_css("thursday", css + "@media(max-width:600px){.cards{flex-direction:column}}")
        with self.assertRaises(ValueError):
            check_css("wednesday", css.replace("wrap: wrap", "wrap: nowrap"))
