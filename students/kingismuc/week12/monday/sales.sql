DROP TABLE IF EXISTS sales;

CREATE TABLE sales(
    id SERIAL PRIMARY KEY,
    customer_type VARCHAR(50) NOT NULL,
    name VARCHAR(100) NOT NULL,
    minutes INTEGER NOT NULL CHECK (minutes > 0)
);
SELECT count(*) FROM sales;
SELECT * FROM sales ORDER by minutes DESC;

INSERT INTO sales (customer_type, name, minutes) 
VALUES ('TeaCustomer', 'Сараа', -5);

SELECT version();