"""Run Monday SQL in a disposable, offline PostgreSQL instance."""
import subprocess
import sys
import time
from pathlib import Path

FILES = ("library.sql", "sales.sql", "README.md", "version.png", "erd.png")


def validate(files):
    for name in ("version.png", "erd.png"):
        if not files[name].startswith(b"\x89PNG\r\n\x1a\n"):
            sys.exit(f"Expected PNG: {name}")
    if "TODO" in files["README.md"] or not files["README.md"].strip():
        sys.exit("Complete the README and replace every TODO.")
    container = subprocess.check_output([
        "docker", "run", "-d", "--rm", "--network=none", "--memory=512m",
        "--pids-limit=80", "--cpus=1", "-e", "POSTGRES_HOST_AUTH_METHOD=trust",
        "postgres:16-alpine"
    ], text=True).strip()

    def sql(query, data=None, role="student"):
        return subprocess.check_output([
            "docker", "exec", "-i", "--user", "postgres", container,
            "psql", "-U", role, "-d", "postgres", "-XqAt", "-v", "ON_ERROR_STOP=1", "-c", query
        ], text=True, input=data, timeout=12).strip()

    try:
        for _ in range(60):
            if subprocess.call(["docker", "exec", container, "pg_isready", "-q",
                                "-h", "127.0.0.1", "-U", "postgres"]) == 0:
                break
            time.sleep(.5)
        else:
            sys.exit("PostgreSQL startup failed")
        sql("CREATE ROLE student LOGIN; GRANT CREATE ON SCHEMA public TO student", role="postgres")
        for name in ("library.sql", "sales.sql"):
            sql(files[name])
        csv = Path(__file__).resolve().parents[1] / "exercises/week12/monday/sales.csv"
        sql("COPY sale(customer_type,name,minutes) FROM STDIN WITH CSV", csv.read_text())
        books = sql("SELECT title,year,name,borrowed FROM book JOIN author ON author.id=book.author_id ORDER BY book.id")
        if books.splitlines() != ["Цагаан сар|1998|Ганбат|f", "Хөх морь|2005|Сараа|f", "Говийн зам|2012|Ганбат|f"]:
            sys.exit("Check the three books, authors, years, order and borrowed values.")
        if sql("SELECT count(*),sum(minutes) FROM sale") != "4|10":
            sys.exit("Check sale rows and minutes.")
        sql("""DO $$ BEGIN
        BEGIN INSERT INTO sale(customer_type,name,minutes) VALUES ('TeaCustomer','Test',-5);
        RAISE EXCEPTION 'Missing minutes check'; EXCEPTION WHEN check_violation THEN NULL; END;
        BEGIN INSERT INTO book(title,author_id) VALUES ('Test',999);
        RAISE EXCEPTION 'Missing author FK'; EXCEPTION WHEN foreign_key_violation THEN NULL; END;
        END $$""")
        print("Monday PostgreSQL checks passed")
    finally:
        subprocess.run(["docker", "rm", "-f", container], check=True)


if __name__ == "__main__":
    folder = Path(sys.argv[1])
    validate({n: (folder/n).read_bytes() if n.endswith(".png") else
              (folder/n).read_text(encoding="utf8") for n in FILES})
