1 - Зөвхөн title, year баганыг сонгоно.
2 - Нэрийн хайлт LIKE 'Эхлэл%' байна.
3 - Том, жижиг үсгийг ялгана.
4 - Хоосон параметр бол тухайн нөхцөлийг алгасна.
5 - Бүх асуулгын төгсгөлд ORDER BY year байна.

-- (А)	?title=Говийн&author=&status=	2
SELECT count(*) FROM book WHERE title LIKE 'Говийн%';
-- (Б)	?title=&author=2&status=available	1
SELECT count(*) FROM book WHERE author_id = 2 AND borrowed = FALSE;
-- (В)	?title=Цагаан&author=1&status=	2
SELECT count(*) FROM book WHERE title LIKE 'Цагаан%' AND author_id = 1;
-- (Г)	?title=Хөх&author=3&status=borrowed	1
SELECT count(*) FROM book WHERE title LIKE 'Хөх%' AND author_id = 3 AND borrowed = TRUE;

SELECT title, year FROM book WHERE title LIKE 'Цагаан%' AND author_id = 1 ORDER BY year;