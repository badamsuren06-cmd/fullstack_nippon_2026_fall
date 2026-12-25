-- 13-р долоо хоног: номын сангийн өгөгдлийн сан (library) — tsmungunkhulug-ийн хувилбар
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

INSERT INTO author (name) VALUES ('Наран'), ('Цэцэг'), ('Ану'), ('Хонгор');

INSERT INTO category (name) VALUES ('Аялгуу'), ('Домог'), ('Намтар'), ('Газар зүй');

INSERT INTO book (title, year, pages, borrowed, author_id, category_id) VALUES
    ('Цасан сар', 1986, 295, TRUE, 2, 2),
    ('Ногоон нутаг', 1992, 130, FALSE, 3, 4),
    ('Шар шувуу', 2011, 325, FALSE, 2, 2),
    ('Цагаан баяр', 2000, 180, FALSE, 3, 3),
    ('Хөх замай', 2015, 130, FALSE, 4, 3),
    ('Уулын хяр', 2000, 180, TRUE, 4, 3),
    ('Талын цэцэг', NULL, NULL, FALSE, 1, 2),
    ('Оргилын дуу', 2008, 85, FALSE, 2, 4),
    ('Амьдралын зам', 2020, 425, FALSE, 1, NULL),
    ('Сэтгэлийн дуу', 2022, 295, TRUE, 4, 2);

INSERT INTO member (name, phone) VALUES ('Бямбаа', '88776655'), ('Тэмүү', NULL), ('Отгоо', '94556677');

INSERT INTO loan (book_id, member_id, days) VALUES (3, 1, 14), (5, 2, 7), (8, 1, 21);

SELECT * FROM category;
SELECT * FROM book;
