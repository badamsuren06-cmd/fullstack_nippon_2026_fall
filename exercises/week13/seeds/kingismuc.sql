-- 13-р долоо хоног: номын сангийн өгөгдлийн сан (library) — kingismuc-ийн хувилбар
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
    pages       INTEGER CHECK (pages > 0),
    borrowed    BOOLEAN NOT NULL DEFAULT FALSE,
    author_id   INTEGER NOT NULL REFERENCES author(id),
    category_id INTEGER REFERENCES category(id)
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

INSERT INTO author (name) VALUES ('Сүхбаатар'), ('Уран'), ('Алтан'), ('Мөнх');

INSERT INTO category (name) VALUES ('Түүх'), ('Шинжлэх ухаан'), ('Аялгуу'), ('Домог');

INSERT INTO book (title, year, pages, borrowed, author_id, category_id) VALUES
    ('Мөнгөн гол', 1989, 265, FALSE, 4, 4),
    ('Ганц мод', 1994, 110, TRUE, 1, 2),
    ('Хос морин', 2014, 315, FALSE, 4, 4),
    ('Сүүн цагаан нутаг', 1998, 164, FALSE, 1, 1),
    ('Барга мод', 2017, 118, FALSE, 2, 1),
    ('Хунгийн дуу', 2003, 172, TRUE, 2, 1),
    ('Хув цагаан', NULL, NULL, FALSE, 3, 4),
    ('Цэнхэр уулс', 2006, 75, FALSE, 4, 2),
    ('Уран хангай', 2018, 407, FALSE, 3, NULL),
    ('Долоон одон', 2022, 281, TRUE, 2, 4);

INSERT INTO member (name, phone) VALUES ('Цээгээ', '89002211'), ('Лхагва', NULL), ('Мөнхөө', '96660044');

INSERT INTO loan (book_id, member_id, days) VALUES (3, 1, 14), (5, 2, 7), (8, 1, 21);

SELECT * FROM category;
SELECT * FROM book;
