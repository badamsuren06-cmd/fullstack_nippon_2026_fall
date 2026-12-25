-- 13-р долоо хоног: номын сангийн өгөгдлийн сан (library) — bilguundelger-ийн хувилбар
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

INSERT INTO author (name) VALUES ('Дорж'), ('Оюун'), ('Түмэн'), ('Марал');

INSERT INTO category (name) VALUES ('Яруу найраг'), ('Хүүхдийн'), ('Түүх'), ('Шинжлэх ухаан');

INSERT INTO book (title, year, pages, borrowed, author_id, category_id) VALUES
    ('Уулын дуу', 1987, 235, FALSE, 2, 2),
    ('Цэцгийн нутаг', 1992, 90, TRUE, 3, 4),
    ('Морин хуур', 2012, 305, FALSE, 2, 2),
    ('Салхины зам', 1996, 148, TRUE, 3, 3),
    ('Хөх нуур', 2015, 106, FALSE, 4, 3),
    ('Алтан навчис', 2001, 164, FALSE, 4, 3),
    ('Үүлэн сүүдэр', NULL, NULL, FALSE, 1, 2),
    ('Цасан бүргэд', 2007, 65, FALSE, 2, 4),
    ('Одны зам', 2019, 389, FALSE, 1, NULL),
    ('Шөнийн тэнгэр', 2022, 267, TRUE, 4, 2);

INSERT INTO member (name, phone) VALUES ('Батаа', '94321100'), ('Сараа', NULL), ('Тулга', '90114455');

INSERT INTO loan (book_id, member_id, days) VALUES (3, 1, 14), (5, 2, 7), (8, 1, 21);

SELECT * FROM category;
SELECT * FROM book;
