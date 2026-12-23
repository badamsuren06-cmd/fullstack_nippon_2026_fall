DROP TABLE IF EXISTS book;
DROP TABLE IF EXISTS author;
ALTER TABLE book

CREATE TABLE author (
    id   SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL
);


CREATE TABLE book (
    id        SERIAL PRIMARY KEY,
    title     VARCHAR(200) NOT NULL,
    year      INTEGER,
    borrowed  BOOLEAN NOT NULL DEFAULT FALSE,
    author_id INTEGER NOT NULL REFERENCES author(id)
);

INSERT INTO author (name) VALUES ('Ганбат'), ('Сараа');
INSERT INTO book (title, year, author_id) VALUES
    ('Цагаан сар', 1998, 1),
    ('Хөх морь', 2005, 2),
    ('Говийн зам', 2012, 1);
INSERT INTO book (title, author_id) VALUES ('Туршилт', 999);
INSERT INTO book (author_id) VALUES (1);
INSERT INTO book (title, year, author_id) VALUES ('Тал нутаг', 2020, 2) RETURNING id;


SELECT * FROM author;

