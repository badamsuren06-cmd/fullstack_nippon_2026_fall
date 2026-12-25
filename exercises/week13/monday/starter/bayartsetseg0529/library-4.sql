-- 13-р долоо хоног, Даваа: номын сангийн өгөгдлийн сан (library) — bayartsetseg0529-ийн хувилбар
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

INSERT INTO author (name) VALUES ('Баяр'), ('Сэлэнгэ'), ('Хулан'), ('Эрдэнэ');

INSERT INTO book (title, year, borrowed, author_id) VALUES
    ('Голын аялгуу', 1988, TRUE, 3),
    ('Тайгын салхи', 1993, FALSE, 4),
    ('Хээрийн цэцэг', 2013, FALSE, 3),
    ('Нуурын долгион', 1997, FALSE, 4),
    ('Улиасны навчис', 2016, TRUE, 1),
    ('Хадын саарал', 2002, FALSE, 1),
    ('Довын үнэг', NULL, FALSE, 2),
    ('Хонины наадам', 2008, TRUE, 3),
    ('Тэмээний жингээ', 2020, FALSE, 2),
    ('Алтан бүргэд', 2021, FALSE, 1);

INSERT INTO member (name, phone) VALUES ('Намраа', '88553311'), ('Энхээ', NULL);

INSERT INTO loan (book_id, member_id, days) VALUES (3, 1, 14), (5, 2, 7), (8, 1, 21);

SELECT * FROM book;
SELECT * FROM loan;
