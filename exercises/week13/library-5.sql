-- 13-р долоо хоног, Мягмар: номын сангийн өгөгдлийн сан (library) — ангилал, хуудасны тоо
-- DBeaver: library өгөгдлийн сан → SQL Editor → энэ файлыг нээгээд Execute SQL Script (Alt+X)
-- 4 зохиолч, 4 ангилал, 10 ном, 3 гишүүн, 3 зээл. Өгөгдлөө эвдсэн бол дахин ажиллуул.

DROP TABLE IF EXISTS loan;
DROP TABLE IF EXISTS member;
DROP TABLE IF EXISTS book;
DROP TABLE IF EXISTS category;
DROP TABLE IF EXISTS author;

CREATE TABLE author (
    id   SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE category (
    id   SERIAL PRIMARY KEY,
    name VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE book (
    id          SERIAL PRIMARY KEY,
    title       VARCHAR(200) NOT NULL,
    year        INTEGER CHECK (year >= 1900),
    pages       INTEGER CHECK (pages > 0),           -- хуудасны тоо
    borrowed    BOOLEAN NOT NULL DEFAULT FALSE,
    author_id   INTEGER NOT NULL REFERENCES author(id),
    category_id INTEGER REFERENCES category(id)      -- NOT NULL биш: ангилалгүй ном байж болно
);

CREATE TABLE member (
    id    SERIAL PRIMARY KEY,
    name  VARCHAR(100) NOT NULL,
    phone VARCHAR(20) UNIQUE
);

CREATE TABLE loan (
    id        SERIAL PRIMARY KEY,
    book_id   INTEGER NOT NULL REFERENCES book(id) ON DELETE CASCADE,
    member_id INTEGER NOT NULL REFERENCES member(id),
    days      INTEGER NOT NULL CHECK (days BETWEEN 1 AND 30)
);

INSERT INTO author (name) VALUES ('Ганбат'), ('Сараа'), ('Номин'), ('Болд');

INSERT INTO category (name) VALUES ('Роман'), ('Яруу найраг'), ('Хүүхдийн'), ('Түүх');

INSERT INTO book (title, year, pages, borrowed, author_id, category_id) VALUES
    ('Цагаан сар',   1998, 320,  FALSE, 1, 1),
    ('Хөх морь',     2005, 64,   FALSE, 2, 3),
    ('Говийн зам',   2012, 280,  FALSE, 1, 1),
    ('Тал нутаг',    2020, 120,  TRUE,  2, 2),
    ('Хөх тэнгэр',   1987, 90,   TRUE,  3, 2),
    ('Алтан намар',  2015, 150,  FALSE, 3, 2),
    ('Хар сүүдэр',   NULL, NULL, FALSE, 4, 1),   -- он, хуудас нь мэдэгдэхгүй
    ('Цагаан шувуу', 2001, 48,   TRUE,  1, 3),
    ('Нарны зам',    2019, 410,  FALSE, 4, NULL),   -- ангилалгүй
    ('Говийн шөнө',  1995, 300,  FALSE, 3, 1);

INSERT INTO member (name, phone) VALUES ('Дорж', '99112233'), ('Оюун', NULL), ('Сүрэн', '88001122');

INSERT INTO loan (book_id, member_id, days) VALUES (4, 1, 14), (5, 2, 7), (8, 1, 21);

SELECT * FROM category;
SELECT * FROM book;
