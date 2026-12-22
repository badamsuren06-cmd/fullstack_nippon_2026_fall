-- 12-р долоо хоног, Лхагва: номын сангийн өгөгдлийн сан (library) — өнөөдрийн өгөгдөл
-- DBeaver: library өгөгдлийн сан → SQL Editor → энэ файлыг нээгээд Execute SQL Script (Alt+X)
-- Мягмарын 4 зохиолч, 10 ном + 2 гишүүн, 3 зээл. Өгөгдлөө эвдсэн бол дахин ажиллуул.

DROP TABLE IF EXISTS loan;      -- loan нь book, member-ийг заадаг тул эхэлж
DROP TABLE IF EXISTS member;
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

CREATE TABLE member (
    id    SERIAL PRIMARY KEY,
    name  VARCHAR(100) NOT NULL,
    phone VARCHAR(20)
);

CREATE TABLE loan (
    id        SERIAL PRIMARY KEY,
    book_id   INTEGER NOT NULL REFERENCES book(id) ON DELETE CASCADE,
    member_id INTEGER NOT NULL REFERENCES member(id),
    days      INTEGER NOT NULL
);

INSERT INTO member (name, phone) VALUES ('Дорж', '99112233'), ('Оюун', NULL);

-- зээлэгдсэн гурван ном: Тал нутаг (4), Хөх тэнгэр (5), Цагаан шувуу (8)
INSERT INTO loan (book_id, member_id, days) VALUES (4, 1, 14), (5, 2, 7), (8, 1, 21);

SELECT * FROM book;
SELECT * FROM loan;
