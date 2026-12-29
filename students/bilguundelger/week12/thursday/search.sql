-- Зөвхөн title, year. Нэрийн хайлт LIKE 'Эхлэл%' (том, жижиг үсэг ялгана).
-- Хоосон параметрийн нөхцөлийг алгасна. ORDER BY year.

-- А: search.html?title=Говийн&author=&status=  (2)
SELECT title, year FROM book WHERE title LIKE 'Говийн%' ORDER BY year;

-- Б: search.html?title=&author=2&status=available  (1)
SELECT title, year FROM book WHERE author_id = 2 AND borrowed = FALSE ORDER BY year;

-- В: search.html?title=Цагаан&author=1&status=  (2)
SELECT title, year FROM book WHERE title LIKE 'Цагаан%' AND author_id = 1 ORDER BY year;

-- Г: search.html?title=Хөх&author=3&status=borrowed  (1)
SELECT title, year FROM book WHERE title LIKE 'Хөх%' AND author_id = 3 AND borrowed = TRUE ORDER BY year;

-- Өөрийн хайлт: search.html?title=&author=&status=borrowed
SELECT title, year FROM book WHERE borrowed = TRUE ORDER BY year;