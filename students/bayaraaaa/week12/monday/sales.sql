-- 12-р долоо хоног, Даваа: 11-р долоо хоногийн sales.csv-ийг хүснэгт болгох
-- DBeaver: library өгөгдлийн сан → SQL Editor → энэ файлыг нээ → Execute SQL Script (Alt+X)

DROP TABLE IF EXISTS sale;

-- TODO 1: sale хүснэгт
--   id            SERIAL PRIMARY KEY
--   customer_type VARCHAR(50)  NOT NULL   -- TeaCustomer, CoffeeCustomer, LunchCustomer
--   name          VARCHAR(100) NOT NULL
--   minutes       INTEGER      NOT NULL CHECK (minutes > 0)
CREATE TABLE sale(
    id SERIAL PRIMARY KEY,
    customer_type VARCHAR(50) NOT NULL,
    name VARCHAR(100) NOT NULL,
    minutes INTEGER NOT NULL CHECK (minutes > 0)
);
-- TODO 2: sales.csv-ийг оруул. Замыг өөрийн компьютер дээрх файлаар соль:
--   COPY sale (customer_type, name, minutes)
--   FROM '/Users/та/…/sql/sales.csv' WITH (FORMAT csv);
--   (Эсвэл DBeaver: sale хүснэгт дээр баруун товч → Import Data → CSV)

-- TODO 3: шалга
--   SELECT count(*) FROM sale;
--   SELECT * FROM sale ORDER BY minutes DESC;
SELECT count(*) FROM sale;
SELECT * FROM sale ORDER BY minutes DESC;
-- TODO 4: дүрэм хамгаалж байгаа эсэхийг үз — энэ нь ажиллах ЁСГҮЙ:
--   INSERT INTO sale (customer_type, name, minutes) VALUES ('TeaCustomer', 'Сараа', -5);
-- INSERT INTO sale (customer_type, name, minutes) VALUES ('TeaCustomer', 'Сараа', -5);
    -- SQL Error [23514]: ERROR: new row for relation "sale" violates check constraint "sale_minutes_check"
    -- Detail: Failing row contains (6, TeaCustomer, Сараа, -5).
SELECT version(); 