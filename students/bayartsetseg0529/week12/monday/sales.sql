-- 12-р долоо хоног, Даваа: 11-р долоо хоногийн sales.csv-ийг хүснэгт болгох
-- DBeaver: library өгөгдлийн сан → SQL Editor → энэ файлыг нээ → Execute SQL Script (Alt+X)

DROP TABLE IF EXISTS sale;

CREATE TABLE sale (
    id SERIAL PRIMARY KEY,
    customer_type VARCHAR(50) NOT NULL,
    name VARCHAR(100) NOT NULL,
    minutes INTEGER NOT NULL CHECK (minutes > 0)
);

-- CSV импортын дараа тусад нь шалгана.
-- SELECT count(*), sum(minutes) FROM sale;
-- SELECT * FROM sale ORDER BY minutes DESC;
-- INSERT INTO sale (customer_type, name, minutes) VALUES ('TeaCustomer', 'Сараа', -5);
