-- 13-р долоо хоног: номын сангийн өгөгдлийн сан (library) — badamsuren06-cmd-ийн хувилбар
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

INSERT INTO author (name) VALUES ('Гэрэл'), ('Тэмүүлэн'), ('Заяа'), ('Бат');

INSERT INTO category (name) VALUES ('Шинжлэх ухаан'), ('Аялгуу'), ('Домог'), ('Намтар');

INSERT INTO book (title, year, pages, borrowed, author_id, category_id) VALUES
    ('Хангайн дуу', 1990, 280, FALSE, 1, 1),
    ('Хөвсгөлийн долгион', 1991, 120, FALSE, 2, 3),
    ('Сэлэнгэ салхи', 2015, 320, TRUE, 1, 1),
    ('Орхоны аялгуу', 1999, 172, TRUE, 2, 2),
    ('Туулын шувуу', 2014, 124, FALSE, 3, 2),
    ('Булган хайрхан', 2004, 176, FALSE, 3, 2),
    ('Монголын баяр', NULL, NULL, FALSE, 4, 1),
    ('Хөх дэлхий', 2007, 80, TRUE, 1, 3),
    ('Нарны туяа', 2019, 416, FALSE, 4, NULL),
    ('Мөнх цас', 2021, 288, FALSE, 3, 1);

INSERT INTO member (name, phone) VALUES ('Алтаа', '90334455'), ('Дулмаа', NULL), ('Чимгээ', '97441122');

INSERT INTO loan (book_id, member_id, days) VALUES (3, 1, 14), (5, 2, 7), (8, 1, 21);

SELECT * FROM category;
SELECT * FROM book;
