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

