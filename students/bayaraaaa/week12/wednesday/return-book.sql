-- 3B: 8 дугаартай «Цагаан шувуу» буцах гүйлгээ
BEGIN;
UPDATE book SET borrowed = FALSE WHERE id = 8;
DELETE FROM loan WHERE book_id = 8;
COMMIT;
