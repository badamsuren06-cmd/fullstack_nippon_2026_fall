-- 12-р долоо хоног, Даваа: 11-р долоо хоногийн sales.csv-ийг хүснэгт болгох
-- DBeaver: library өгөгдлийн сан → SQL Editor → энэ файлыг нээ → Execute SQL Script (Alt+X)

DROP TABLE IF EXISTS sale;

-- TODO 1: sale хүснэгт үүсгэх
CREATE TABLE sale (
    id            SERIAL PRIMARY KEY,
    customer_type VARCHAR(50)  NOT NULL,  -- TeaCustomer, CoffeeCustomer, LunchCustomer
    name          VARCHAR(100) NOT NULL,
    minutes       INTEGER      NOT NULL CHECK (minutes > 0)
);

-- TODO 2: sales.csv-ийг оруулах
-- Замыг өөрийн компьютер дээрх sales.csv файлын бодит замаар солиорой.
-- (Хэрэв CSV файлын эхний мөр нь толгой гарчигтай бол WITH (FORMAT csv, HEADER true) гэж бичээрэй.)
COPY sale (customer_type, name, minutes)
FROM '/Users/та/…/sql/sales.csv' WITH (FORMAT csv);

-- Эсвэл DBeaver-ийн цэсээр оруулах бол дээрх COPY мөрийг түр коммент (--) болгоод:
-- sale хүснэгт дээр баруун товч → Import Data → CSV → файлаа сонгоод оруулж болно.

-- TODO 3: шалгах
SELECT count(*) FROM sale;
SELECT * FROM sale ORDER BY minutes DESC;

-- TODO 4: дүрэм хамгаалж байгаа эсэхийг үзэх — энэ нь ажиллах ЁСГҮЙ:
-- (Энэ мөрийг тусад нь сонгож Ctrl+Enter / Cmd+Enter-ээр ажиллуулаарай.)
INSERT INTO sale (customer_type, name, minutes)
VALUES ('TeaCustomer', 'Сараа', -5);