-- 2010 оноос өмнөх номын нэр, оныг оноор нь өсөх дарааллаар харуулах нэг SELECT бич.
SELECT title, "year" FROM book WHERE "year" < 2010 ORDER BY "year" ASC;
--	title       |year|
--	------------+----+
--	Хөх тэнгэр  |1987|
--	Говийн шөнө |1995|
--	Цагаан сар  |1998|
--	Цагаан шувуу|2001|
--	Хөх морь    |2005|

SELECT name FROM author ORDER BY name ASC;
--	name  |
--	------+
--	Болд  |
--	Ганбат|
--	Номин |
--	Сараа |

--- 3B (WHERE) — 3 мөр. 2000 аас өмнөх оны бүх номны нэр болон жил багана.
SELECT title, year FROM book WHERE year < 2000;
--	title      |year|
--	-----------+----+
--	Цагаан сар |1998|
--	Хөх тэнгэр |1987|
--	Говийн шөнө|1995|

--- 3D (NULL) — 10 биш 9 мөр: «Хар сүүдэр»-ийн year нь NULL. NULL < 2000 ч, NULL >= 2000 ч «үнэн» биш — мэдэгдэхгүй утгыг харьцуулж болохгүй тул WHERE тэр мөрийг хаяна.
SELECT title FROM book WHERE year < 2000 OR year >= 2000;
--	title       |
--	------------+
--	Цагаан сар  |
--	Хөх морь    |
--	Говийн зам  |
--	Тал нутаг   |
--	Хөх тэнгэр  |
--	Алтан намар |
--	Цагаан шувуу|
--	Нарны зам   |
--	Говийн шөнө |

--- 4B (ORDER BY, LIMIT) — (ORDER BY year DESC LIMIT 3) ихээс нь 3 мөр дуудхад хоосон жилтэй нь хамгын эхэнд дуудагдаж байна.
SELECT title, year FROM book ORDER BY year;
--	title       |year|
--	------------+----+
--	Хөх тэнгэр  |1987|
--	Говийн шөнө |1995|
--	Цагаан сар  |1998|
--	Цагаан шувуу|2001|
--	Хөх морь    |2005|
--	Говийн зам  |2012|
--	Алтан намар |2015|
--	Нарны зам   |2019|
--	Тал нутаг   |2020|
--	Хар сүүдэр  |    |
SELECT title, year FROM book ORDER BY year DESC LIMIT 3;
--	title     |year|
--	----------+----+
--	Хар сүүдэр|    |
--	Тал нутаг |2020|
--	Нарны зам |2019|

--- 4C (COUNT) —
SELECT COUNT(*) FROM book;
--	count|
--	-----+
--	   10|
SELECT COUNT(*) FROM book WHERE borrowed = TRUE;
--	count|
--	-----+
--	    3|
SELECT COUNT(year) FROM book;
--	count|
--	-----+
--	    9|
--- 6B (HTML бүтэц) —