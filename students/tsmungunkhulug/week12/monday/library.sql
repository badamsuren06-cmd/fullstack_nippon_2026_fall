-- 12-р долоо хоног, Даваа: номын сангийн өгөгдлийн сан (library)
-- DBeaver: library өгөгдлийн сан → SQL Editor → энэ файлыг нээгээд Execute SQL Script (Alt+X)

DROP TABLE IF EXISTS book;
DROP TABLE IF EXISTS author;

CREATE TABLE author (
    id   SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL
);


CREATE TABLE book (
    id        SERIAL PRIMARY KEY,
    title     VARCHAR(200) NOT NULL,
    year      INTEGER,
    borrowed  BOOLEAN NOT NULL DEFAULT FALSE,
    author_id INTEGER NOT NULL REFERENCES author(id)
);

INSERT INTO author (name) VALUES ('Ганбат'), ('Сараа'), ('Номин'), ('Болд');

INSERT INTO book (title, year, borrowed, author_id) VALUES
    ('Цагаан сар',   1998, FALSE, 1),
    ('Хөх морь',     2005, FALSE, 2),
    ('Говийн зам',   2012, FALSE, 1);

SELECT * FROM author;
SELECT * FROM book;
