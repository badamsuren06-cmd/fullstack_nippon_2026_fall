DROP TABLE IF EXISTS sale;

CREATE TABLE sale(
    id SERIAL PRIMARY KEY,
    customer_type VARCHAR(50) NOT NULL,
    name VARCHAR(100) NOT NULL,
    minutes INTEGER NOT NULL CHECK (minutes > 0)
);
SELECT count(*) FROM sale;
SELECT * FROM sale ORDER by minutes DESC;

-- INSERT INTO sale (customer_type, name, minutes) VALUES ('TeaCustomer', 'Сараа', -5);

SELECT version();
