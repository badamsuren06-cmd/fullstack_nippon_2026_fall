-- 2010 оноос өмнөх номын нэр, оныг оноор нь өсөх дарааллаар харуулах нэг SELECT бич.
SELECT title, year
FROM book
WHERE "year" < 2010 OR "year" IS NULL
ORDER BY "year" ASC;