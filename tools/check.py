"""Validate the PR merge tree using tests from the base branch."""
import os
import subprocess
import sys


def git(*args):
    return subprocess.check_output(["git", *args])


def check():
    target = os.environ["GITHUB_SHA"]
    changes = git("diff", "--no-renames", "--name-only", "-z", "HEAD", target).split(b"\0")[:-1]
    changes = [p for p in changes if p.rsplit(b"/", 1)[-1] != b".DS_Store"]
    if os.environ["FORK"] == "false" and not any(p.startswith(b"students/") for p in changes):
        print("Course maintenance PR. No student submissions changed.")
        return
    prefix = f"students/{os.environ['AUTHOR']}/"
    days = [(week, day) for week in ("week12", "week13")
            for day in ("monday", "tuesday", "wednesday", "thursday", "friday")
            if any(p.startswith(f"{prefix}{week}/{day}/".encode()) for p in changes)]
    if len(days) != 1:
        sys.exit(f"Submit exactly one week and day under {prefix}")
    week, day = days[0]
    if week == "week13":
        import week13
        FILES = week13.FILES[day]
        def validate(files):
            week13.validate(day, files, os.environ["AUTHOR"])
    elif day == "monday":
        from monday import FILES, validate
    elif day == "tuesday":
        from week12 import FILES, validate
    else:
        import pages
        FILES = pages.FILES[day]
        def validate(files):
            pages.validate(day, files)
    folder = f"{prefix}{week}/{day}/"
    if set(changes) != {(folder + name).encode() for name in FILES}:
        sys.exit(f"Submit only {', '.join(FILES)} in {folder}")
    files = {}
    for name in FILES:
        path = folder + name
        obj = f"{target}:{path}"
        limit = 2097152 if name.endswith(".png") else 65536
        if (not git("ls-tree", target, "--", path).startswith(b"100644 blob ")
                or int(git("cat-file", "-s", obj)) > limit):
            sys.exit(f"Expected regular file up to {limit} bytes: {name}")
        data = git("show", obj)
        files[name] = data if name.endswith(".png") else data.decode("utf8")
    validate(files)



if __name__ == "__main__":
    try:
        check()
    except ValueError as error:
        sys.exit(str(error))
