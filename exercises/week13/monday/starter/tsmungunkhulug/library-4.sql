-- 13-р долоо хоног, Даваа: номын сангийн өгөгдлийн сан (library) — tsmungunkhulug-ийн хувилбар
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

INSERT INTO author (name) VALUES ('Наран'), ('Цэцэг'), ('Ану'), ('Хонгор');

INSERT INTO book (title, year, borrowed, author_id) VALUES
    ('Цасан сар', 1986, TRUE, 2),
    ('Ногоон нутаг', 1992, FALSE, 3),
    ('Шар шувуу', 2011, FALSE, 2),
    ('Цагаан баяр', 2000, FALSE, 3),
    ('Хөх замай', 2015, FALSE, 4),
    ('Уулын хяр', 2000, TRUE, 4),
    ('Талын цэцэг', NULL, FALSE, 1),
    ('Оргилын дуу', 2008, FALSE, 2),
    ('Амьдралын зам', 2020, FALSE, 1),
    ('Сэтгэлийн дуу', 2022, TRUE, 4);

INSERT INTO member (name, phone) VALUES ('Бямбаа', '88776655'), ('Тэмүү', NULL);

INSERT INTO loan (book_id, member_id, days) VALUES (3, 1, 14), (5, 2, 7), (8, 1, 21);

SELECT * FROM book;
SELECT * FROM loan;
