-- 13-р долоо хоног: номын сангийн өгөгдлийн сан (library) — bayartsetseg0529-ийн хувилбар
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

INSERT INTO author (name) VALUES ('Баяр'), ('Сэлэнгэ'), ('Хулан'), ('Эрдэнэ');

INSERT INTO category (name) VALUES ('Хүүхдийн'), ('Түүх'), ('Шинжлэх ухаан'), ('Аялгуу');

INSERT INTO book (title, year, pages, borrowed, author_id, category_id) VALUES
    ('Голын аялгуу', 1988, 250, TRUE, 3, 3),
    ('Тайгын салхи', 1993, 100, FALSE, 4, 1),
    ('Хээрийн цэцэг', 2013, 310, FALSE, 3, 3),
    ('Нуурын долгион', 1997, 156, FALSE, 4, 4),
    ('Улиасны навчис', 2016, 112, TRUE, 1, 4),
    ('Хадын саарал', 2002, 168, FALSE, 1, 4),
    ('Довын үнэг', NULL, NULL, FALSE, 2, 3),
    ('Хонины наадам', 2008, 70, TRUE, 3, 1),
    ('Тэмээний жингээ', 2020, 398, FALSE, 2, NULL),
    ('Алтан бүргэд', 2021, 274, FALSE, 1, 3);

INSERT INTO member (name, phone) VALUES ('Намраа', '88553311'), ('Энхээ', NULL), ('Гомбо', '95557788');

INSERT INTO loan (book_id, member_id, days) VALUES (3, 1, 14), (5, 2, 7), (8, 1, 21);

SELECT * FROM category;
SELECT * FROM book;
