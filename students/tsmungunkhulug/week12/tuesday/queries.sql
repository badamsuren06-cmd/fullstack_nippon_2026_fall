-- 2010 оноос өмнөх номын нэр, оныг оноор нь өсөх дарааллаар харуулах нэг SELECT бич.
select title, year 
from book where year < 2010
order by year asc;