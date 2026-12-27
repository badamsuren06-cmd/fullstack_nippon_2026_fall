-- TODO — 8 дугаартай «Цагаан шувуу» буцах гүйлгээг бич (хичээлийн 3B).
-- BEGIN ... COMMIT дотор: book.borrowed = FALSE, loan-оос түүний мөрийг устга.
BEGIN;
	UPDATE book SET borrowed = FALSE WHERE id = 8;
	DELETE FROM loan WHERE book_id = 8;
COMMIT;
	SELECT COUNT(*) FROM book WHERE borrowed = TRUE;
	SELECT COUNT(*) FROM loan;
-- Дараа нь шалга: SELECT COUNT(*) FROM book WHERE borrowed = TRUE; (2)
--	count|
--	-----+
--	    2|
--               SELECT COUNT(*) FROM loan; (2)
--	count|
--	-----+
--	    2|

BEGIN;
	UPDATE book SET borrowed = TRUE;
	SELECT COUNT(*) FROM book WHERE borrowed = TRUE;
ROLLBACK;
	SELECT COUNT(*) FROM book WHERE borrowed = TRUE;	

BEGIN;
	UPDATE book SET borrowed = TRUE WHERE id = 2;
	INSERT INTO loan (book_id, member_id, days) VALUES (2, 9, 14);
	SELECT COUNT(*) FROM loan;
ROLLBACK;
	SELECT borrowed FROM book WHERE id = 2;

DELETE FROM author WHERE id = 4;
DELETE FROM book WHERE id = 4;
SELECT COUNT(*) FROM loan;