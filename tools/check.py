"""Validate the PR merge tree using tests from the base branch."""
import os
import subprocess
import sys


def git(*args):
    return subprocess.check_output(["git", *args])


def check():
    target = os.environ["GITHUB_SHA"]
    changes = git("diff", "--no-renames", "--name-only", "-z", "HEAD", target).split(b"\0")[:-1]
    if os.environ["FORK"] == "false" and not any(p.startswith(b"students/") for p in changes):
        print("Course maintenance PR. No student submissions changed.")
        return
    day = "tuesday"
    if any(p.startswith(f"students/{os.environ['AUTHOR']}/week12/monday/".encode()) for p in changes):
        day = "monday"
        from monday import FILES, validate
    else:
        from week12 import FILES, validate
    folder = f"students/{os.environ['AUTHOR']}/week12/{day}/"
    if any(p.startswith(folder.encode()) for p in changes):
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
        return

    path = f"students/{os.environ['AUTHOR']}/exercise_01/answer.js"
    if changes != [path.encode()]:
        sys.exit(f"Change only {path}. Check your branch and GitHub username.")
    obj = f"{target}:{path}"
    if not git("ls-tree", target, "--", path).startswith(b"100644 blob ") or int(git("cat-file", "-s", obj)) > 16384:
        sys.exit("Submit a regular JavaScript file up to 16 KiB.")
    # Only the answer and public tests enter the disposable container.
    with open("answer.js", "wb") as answer:
        answer.write(git("show", obj))
    subprocess.run([
        "docker", "run", "--rm", "--network=none", "--read-only",
        "--cap-drop=ALL", "--security-opt=no-new-privileges", "--user=1000:1000",
        "--memory=256m", "--pids-limit=64", "--cpus=1",
        "-v", f"{os.getcwd()}/answer.js:/app/answer.js:ro",
        "-v", f"{os.getcwd()}/exercises/exercise_01/test.js:/app/test.js:ro",
        "node:22-alpine", "node", "/app/test.js"
    ], check=True, timeout=90)


if __name__ == "__main__":
    check()
