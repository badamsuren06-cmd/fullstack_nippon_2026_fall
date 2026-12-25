-- (А) Зохиолч бүрийн номын тоо, нийт ба дундаж хуудас (GROUP BY)
SELECT a.name, COUNT(*), SUM(b.pages), CAST(AVG(b.pages) AS INTEGER)
FROM author a
JOIN book b ON ...
GROUP BY ...
ORDER BY ...;

-- (Б)-(Г) Хичээлийн гэрийн даалгаврын асуулгууд
-- (Д) HAVING ашигласан өөрийн тайлан
