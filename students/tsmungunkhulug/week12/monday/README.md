# W12D01

![PostgreSQL](version.png)
![ERD](erd.png)

- 5D — Аль команд яагаад алдаа өгсөн бэ? Сүүлийн номын id яагаад ийм утгатай болсон бэ?
- 3 uulaa aldaa ugsun 
- INSERT INTO book (title, author_id) VALUES ('Туршилт', 999); id 999 baij bolohgui
- INSERT INTO book (author_id) VALUES (1); title null baij bolohgui
-INSERT INTO book (title, year, author_id) VALUES ('Тал нутаг', 2020, 2) RETURNING id; year gedeg ni "year" iim baih ystoi 
- 3 nom baigaa ucraas 3 bolson
- CSV — Мөрийн тоо, нийт минут, хамгийн удаан үйлчлүүлсэн хүн, -5 минутын туршилтын үр дүнг бич.
    * muriin too - 4
    * niit minute - 10
    * hamgiin udaan uilchluulsen - Болд
    * SQL Error [23514]: ERROR: new row for relation "sale" violates check constraint "sale_minutes_check" Detail: Failing row contains (6, TeaCustomer, Сараа, -5).

- Багийн GitHub холбоос болон өөрийн issue
