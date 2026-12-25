-- 13-р долоо хоног, Даваа: номын сангийн өгөгдлийн сан (library) — kingismuc-ийн хувилбар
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

INSERT INTO author (name) VALUES ('Сүхбаатар'), ('Уран'), ('Алтан'), ('Мөнх');

INSERT INTO book (title, year, borrowed, author_id) VALUES
    ('Мөнгөн гол', 1989, FALSE, 4),
    ('Ганц мод', 1994, TRUE, 1),
    ('Хос морин', 2014, FALSE, 4),
    ('Сүүн цагаан нутаг', 1998, FALSE, 1),
    ('Барга мод', 2017, FALSE, 2),
    ('Хунгийн дуу', 2003, TRUE, 2),
    ('Хув цагаан', NULL, FALSE, 3),
    ('Цэнхэр уулс', 2006, FALSE, 4),
    ('Уран хангай', 2018, FALSE, 3),
    ('Долоон одон', 2022, TRUE, 2);

INSERT INTO member (name, phone) VALUES ('Цээгээ', '89002211'), ('Лхагва', NULL);

INSERT INTO loan (book_id, member_id, days) VALUES (3, 1, 14), (5, 2, 7), (8, 1, 21);

SELECT * FROM book;
SELECT * FROM loan;
