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
    ('Говийн зам',   2012, FALSE, 1),
    ('Тал нутаг',    2020, TRUE,  2),
    ('Хөх тэнгэр',   1987, TRUE,  3),
    ('Алтан намар',  2015, FALSE, 3),
    ('Хар сүүдэр',   NULL, FALSE, 4),   -- он нь мэдэгдэхгүй
    ('Цагаан шувуу', 2001, TRUE,  1),
    ('Нарны зам',    2019, FALSE, 4),
    ('Говийн шөнө',  1995, FALSE, 3);

SELECT * FROM author;
SELECT * FROM book;
