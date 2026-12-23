-- 12-р долоо хоног, Даваа: 11-р долоо хоногийн sales.csv-ийг хүснэгт болгох
-- DBeaver: library өгөгдлийн сан → SQL Editor → Execute SQL Script (Alt+X)

DROP TABLE IF EXISTS sale;

-- TODO 1: sale хүснэгт
CREATE TABLE sale (
    id            SERIAL PRIMARY KEY,
    customer_type VARCHAR(50)  NOT NULL,   -- TeaCustomer, CoffeeCustomer, LunchCustomer
    name          VARCHAR(100) NOT NULL,
    minutes       INTEGER      NOT NULL CHECK (minutes > 0)
);

-- TODO 2: замыг өөрийн файлын замаар соль.
-- CSV-ийн эхний мөр гарчиг бол: WITH (FORMAT csv, HEADER true)
-- COPY sale (customer_type, name, minutes)
-- FROM '/Users/yourname/Downloads/sales.csv' WITH (FORMAT csv);

-- TODO 3: шалга
SELECT count(*) FROM sale;
SELECT * FROM sale ORDER BY minutes DESC;


-- TODO 4: дүрэм ажиллаж байгааг шалгах. Энэ нь алдаа өгөх ЁСТОЙ.
-- Тайлбарыг нь авалгүйгээр мөрийг сонгоод, "--"-гүй хэсгийг тусад нь ажиллуул,
-- эсвэл "--"-г арилгаад Ctrl+Enter дар.
-- INSERT INTO sale (customer_type, name, minutes) VALUES ('TeaCustomer', 'Бат', 0);

