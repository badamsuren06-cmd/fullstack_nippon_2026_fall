# W12D01

![PostgreSQL](version.png)
![ERD](erd.png)

- 5D — Аль команд яагаад алдаа өгсөн бэ? Сүүлийн номын id яагаад ийм утгатай болсон бэ? 
    * INSERT INTO book (title, author_id) VALUES ('Алга', 9);
        - SQL Error [23503]: ERROR: insert or update on table "book" violates foreign key constraint "book_author_id_fkey" 
        - Detail: Key (author_id)=(9) is not present in table "author".
    * INSERT INTO book (author_id) VALUES (1);
        - SQL Error [23502]: ERROR: null value in column "title" of relation "book" violates not-null constraint
        - Detail: Failing row contains (5, null, null, f, 1).
    * INSERT INTO book (title, year, author_id) VALUES ('Тал нутаг', 2020, 2);
        - Гурав дахь нь амжилттай, id нь 6: бүтэлгүйтсэн хоёр оролдлого ч SERIAL-ийн 4, 5-ыг «зарцуулсан». id дараалал цоорхойтой байж болно — зүгээр.
    * SELECT id, title FROM book ORDER BY id;
        id|title     |
        --+----------+
         1|Цагаан сар|
         2|Хөх морь  |
         3|Говийн зам|
         6|Тал нутаг |
- CSV — Мөрийн тоо, нийт минут, хамгийн удаан үйлчлүүлсэн хүн, -5 минутын туршилтын үр дүнг бич. 
    * Мөрийн тоо - 4
    * Нийт минут - 10
    * Хамагийн удаан үйлчлүүлсэн хүн - Болд
    *   - -5 минутийн үр дүнг бич - SQL Error [23514]: ERROR: new row for relation "sale" violates check constraint "sale_minutes_check"
        - Detail: Failing row contains (5, TeaCustomer, Сараа, -5).
- Багийн GitHub холбоос болон өөрийн issue — 
    * https://github.com/bayaraaaa/fullstack_nippon_2026_fall
