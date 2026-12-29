# W12D04 · Бүртгэлийн маягт ба номын хайлт

# Лаборатори / Дасгалын тэмдэглэл (2A–4C)

> Тэмдэглэл: ГД 4-ийн өөрийн хайлтын хаяг ба үр дүн.
```sql
(А)	?title=Говийн&author=&status=	(2)
 SELECT count(*) FROM book WHERE title LIKE 'Говийн%';

(Б)	?title=&author=2&status=available	(1)
SELECT count(*) FROM book WHERE author_id = 2 AND borrowed = FALSE;

(В)	?title=Цагаан&author=1&status=	(2)
SELECT count(*) FROM book WHERE title LIKE 'Цагаан%' AND author_id = 1;

(Г)	?title=Хөх&author=3&status=borrowed	(1)
SELECT count(*) FROM book WHERE title LIKE 'Хөх%' AND author_id = 3 AND borrowed = TRUE;


## Дасгал 2: SQL асуулга, шинэчлэлт ба гүйлгээ (2A–2D)

### 2A — SELECT
    SELECT title, year FROM book WHERE borrowed = FALSE AND year > 2010 ORDER BY year DESC;
        Үр дүн: Нарны зам (2019), Алтан намар (2015), Говийн зам (2012).
        Ажиглалт: «Тал нутаг» (2020) зээлэгдсэн тул ороогүй; «Хар сүүдэр»-ийн NULL он > 2010 нөхцөлд тохирохгүй.

### 2B — UPDATE, дараа нь DELETE
    UPDATE book SET year = 2000 WHERE year IS NULL;
    DELETE FROM book WHERE year <= 2000 AND borrowed = FALSE;
    SELECT COUNT(*) FROM book;
        Ажиглалт:
        UPDATE: 1 («Хар сүүдэр» 2000 он болсон).
        DELETE: 3 (Цагаан сар, Говийн шөнө, Хар сүүдэр; «Хөх тэнгэр» (1987) зээлэгдсэн тул үлдсэн; UPDATE-гүй бол 2 байх байсан).
        COUNT(*): 7.

### 2C — Гүйлгээ ба CASCADE
    BEGIN;
    DELETE FROM book WHERE id = 5;
    SELECT COUNT(*) FROM loan;
    ROLLBACK;
    SELECT COUNT(*) FROM loan;
        Ажиглалт: Эхний COUNT(*) нь 2 («Хөх тэнгэр»-ийн зээл CASCADE-ээр хамт устсан), ROLLBACK-ийн дараа 3 болж ном ч, зээл ч буцсан. CASCADE устгалт гүйлгээний нэг хэсэг.

### 2D — COMMIT-ийн дараа ROLLBACK
    BEGIN;
    UPDATE author SET name = 'Болдбаатар' WHERE id = 4;
    COMMIT;
    ROLLBACK;
    SELECT name FROM author WHERE id = 4;
        Ажиглалт: ROLLBACK үед идэвхтэй гүйлгээгүй (there is no transaction in progress) анхааруулга гарч, SELECT дээр Болдбаатар хэвээр хадгалагдсан.

## Дасгал 3: Улаан асуулга — алдаанаас дүрэм олох (3A–3D)

### 3A — Шинэ ном (23503)
    INSERT INTO book (title, year, author_id) VALUES ('Шинэ ном', 2024, 7);
        Алдаа: SQL Error [23503]: insert or update on table "book" violates foreign key constraint "book_author_id_fkey"
        Засвар: 7 дугаартай зохиолч байхгүй тул 1–4-ийн аль нэгийг ашиглах эсвэл эхлээд зохиолч нэмнэ.

### 3B — Нэргүй гишүүн (23502)
    INSERT INTO member (phone) VALUES ('88001122');
        Алдаа: SQL Error [23502]: null value in column "name" of relation "member" violates not-null constraint
        Засвар: INSERT INTO member (name, phone) VALUES ('Сүрэн', '88001122'); — бичээгүй багана NULL болдог.

### 3C — Гишүүн устгах (23503)
    DELETE FROM member WHERE id = 1;
        Алдаа: SQL Error [23503]: update or delete on table "member" violates foreign key constraint "loan_member_id_fkey" on table "loan"
        Засвар: Дорж хоёр ном зээлсэн хэвээр бөгөөд ON DELETE заагаагүй тул эхлээд номыг буцаах гүйлгээ хийж, дараа нь гишүүнийг устгана.

### 3D — Хэдэн хоног? (23502)
    INSERT INTO loan (book_id, member_id) VALUES (1, 2);
        Алдаа: SQL Error [23502]: null value in column "days" of relation "loan" violates not-null constraint
        Засвар: INSERT INTO loan (book_id, member_id, days) VALUES (1, 2, 14); (book_id, member_id зөв байсан).

## Дасгал 4: HTML форм (4A–4C)

### 4A — Илгээхэд хаягт юу гарах вэ?
    Сүрэн / 88001122 илгээхэд: member-form.html?name=Сүрэн&phone=88001122 (түлхүүр нь id биш name).
    name="phone"-ийг хасвал: ?name=Сүрэн.

### 4B — Label дарахад юу ч болохгүй
    <label for="phone"> ба <input type="text" id="tel" name="phone"> таарахгүй байгаа тул аль нэгийг нь ижил болгоно. Дэлгэц уншигч (screen reader) холбоосгүй бол «Утас» гэж уншиж чадахгүй.

### 4C — Хаягаас SQL рүү
    INSERT INTO member (name, phone) VALUES ('Сүрэн', '88001122');
    INSERT INTO member (name, phone) VALUES ('Гэрэл', '');

    SELECT COUNT(*) FROM member WHERE phone IS NULL;
    SELECT COUNT(*) FROM member WHERE phone = '';
        Ажиглалт: IS NULL нь 1 (Оюун), = '' нь 1 (Гэрэл). Хоосон талбар NULL биш '' болж ирэх тул сервер талд NULL болгох эсэхээ шийднэ.
        <ElicitationsGroup message="Дараагийн алхам:">
        <Elicitation label="Git commit ба push хийх дараалал" query="README.md файлын өөрчлөлтийг Git дээр stage, commit, push хийх командуудыг бичиж өг."/>
        <Elicitation label="member-form.html бүрэн файл бэлтгэх" query="4A ба 4B дасгалын шаардлагыг хангасан бүрэн member-form.html файл бичиж өг."/>
        <Elicitation label="Хоосон мөрийг NULL болгох SQL жишээ" query="HTML формоос ирсэн хоосон тэмдэгт мөр ('') утгыг SQL дээр NULL болгох жишээ үзүүл."/>
        </ElicitationsGroup>