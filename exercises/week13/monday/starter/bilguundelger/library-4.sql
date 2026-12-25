-- 13-р долоо хоног, Даваа: номын сангийн өгөгдлийн сан (library) — bilguundelger-ийн хувилбар
-- DBeaver: library өгөгдлийн сан → SQL Editor → энэ файлыг нээгээд Execute SQL Script (Alt+X)
-- 10 ном, 2 гишүүн, 3 зээл + TODO 1, TODO 2. Өгөгдлөө эвдсэн бол дахин ажиллуул.

DROP TABLE IF EXISTS loan;
DROP TABLE IF EXISTS member;
DROP TABLE IF EXISTS book;
DROP TABLE IF EXISTS author;

CREATE TABLE author (
    id   SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE book (
    id        SERIAL PRIMARY KEY,
    title     VARCHAR(200) NOT NULL,
    year      INTEGER CHECK (year >= 1900),
    borrowed  BOOLEAN NOT NULL DEFAULT FALSE,
    author_id INTEGER NOT NULL REFERENCES author(id)
);

CREATE TABLE member (
    id    SERIAL PRIMARY KEY,
    name  VARCHAR(100) NOT NULL,
    phone VARCHAR(20)                            -- TODO 1: нэг утас хоёр гишүүнд байж болохгүй
);

CREATE TABLE loan (
    id        SERIAL PRIMARY KEY,
    book_id   INTEGER NOT NULL REFERENCES book(id) ON DELETE CASCADE,
    member_id INTEGER NOT NULL REFERENCES member(id),
    days      INTEGER NOT NULL                   -- TODO 2: 1-ээс 30 хоног
);

INSERT INTO author (name) VALUES ('Дорж'), ('Оюун'), ('Түмэн'), ('Марал');

INSERT INTO book (title, year, borrowed, author_id) VALUES
    ('Уулын дуу', 1987, FALSE, 2),
    ('Цэцгийн нутаг', 1992, TRUE, 3),
    ('Морин хуур', 2012, FALSE, 2),
    ('Салхины зам', 1996, TRUE, 3),
    ('Хөх нуур', 2015, FALSE, 4),
    ('Алтан навчис', 2001, FALSE, 4),
    ('Үүлэн сүүдэр', NULL, FALSE, 1),
    ('Цасан бүргэд', 2007, FALSE, 2),
    ('Одны зам', 2019, FALSE, 1),
    ('Шөнийн тэнгэр', 2022, TRUE, 4);

INSERT INTO member (name, phone) VALUES ('Батаа', '94321100'), ('Сараа', NULL);

INSERT INTO loan (book_id, member_id, days) VALUES (3, 1, 14), (5, 2, 7), (8, 1, 21);

SELECT * FROM book;
SELECT * FROM loan;
