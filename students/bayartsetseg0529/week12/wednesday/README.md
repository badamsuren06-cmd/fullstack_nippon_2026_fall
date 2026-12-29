# W12D03 · Гүйлгээ ба номын дэлгэрэнгүй хуудас
* 2A : Updated Rows: 3, COUNT:5
* 2B : Номын тоо: 9
* 2C : Updated Rows: 8
* 3A : Эхний COUNT: 8 — WHERE-гүй тул бүх ном «зээлэгдсэн» боллоо. ROLLBACK-ийн дараа: 3 — алдаа арилсан
* 3C : INSERT : ERROR insert or update on table "loan" violates foreign key constraint "loan_member_id_fkey"
SELECT : ERROR current transaction is aborted, commands ignored until end of transaction block
ROLLBACK : borrowed нь false амжилттай болсон UPDATE ч буцсан.
* 4A : зохиолчийг устгахад foreign key алдаа гарсан, номыг устгахад зээл нь CASCADE-ээр устаж, loan 2 мөр үлдсэн.
* 5A : «Хөх тэнгэр», 1987, зээлэгдсэн, зохиолч нь Номин.
* 5B : catalog.html болон book-5.html хооронд холбоос хоёр чиглэлд ажилласан.


## Мөрийн тоо ба гүйлгээний үр дүн

* Буцаахаас өмнө: loan хүснэгтэд 3 мөр байсан (library-3.sql).
* «Цагаан шувуу» (id = 8)-г BEGIN ... COMMIT дотор буцаасны дараа: borrowed = TRUE ном 2, loan хүснэгтийн мөр 2.

