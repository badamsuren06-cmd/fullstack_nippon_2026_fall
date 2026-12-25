# W12D03 · Лхагва — Гүйлгээ ба номын дэлгэрэнгүй хуудас

[Хичээл](https://java-itpec-web-fullstack.web.app/week-12/03-wednesday-update-delete-transactions.html) · [Эх файлууд](starter/) · [Дадлагын сан](../library-3.sql) · [Ангийн заавар](../../../README.md)

Хичээлийн дугаарласан дасгалуудыг эхлээд хий. Дадлагын сангийн скрипт хүснэгтүүдийг устгаж дахин үүсгэдэг тул зөвхөн тусдаа туршилтын санд ажиллуул.

Хичээлийн асуултууд: [2A–2C](https://java-itpec-web-fullstack.web.app/week-12/03-wednesday-update-delete-transactions.html#update-delete) · [3A, 3C](https://java-itpec-web-fullstack.web.app/week-12/03-wednesday-update-delete-transactions.html#transactions) · [4A](https://java-itpec-web-fullstack.web.app/week-12/03-wednesday-update-delete-transactions.html#fk-delete) · [5A–5B](https://java-itpec-web-fullstack.web.app/week-12/03-wednesday-update-delete-transactions.html#detail-page)

1. GitHub дээр fork-оо **Sync fork → Update branch** дар. Өмнөх ажлынхаа `fullstack_nippon_2026_fall` хавтаст Terminal нээж, `YOUR_LOGIN`-ийг GitHub нэрээрээ сольж дараах командуудыг ажиллуул. Шинэ салбар `main`-аас үүсэх тул PR-д зөвхөн энэ өдрийн файлууд орно.

```bash
git switch main
git pull --ff-only origin main
git switch -c w12-d03
folder=students/YOUR_LOGIN/week12/wednesday
mkdir -p "$folder"
cp exercises/week12/wednesday/starter/* "$folder/"
```

2. Мягмарын `catalog.html`-г хуул. Мягмарын PR нэгтгэгдсэн бол шинэчилсэн `main`-аас, нээлттэй хэвээр бол өөрийн `w12_d02_catalog` салбараас авна.

```bash
tuesday=students/YOUR_LOGIN/week12/tuesday/catalog.html
if [ -f "$tuesday" ]; then
  cp "$tuesday" "$folder/catalog.html"
elif git cat-file -e "w12_d02_catalog:$tuesday" 2>/dev/null; then
  git show "w12_d02_catalog:$tuesday" > "$folder/catalog.html"
else
  echo "catalog.html олдсонгүй — Мягмарын салбарын нэр (w12_d02_catalog) болон YOUR_LOGIN-оо шалга"
fi
```

3. `catalog.html`-ийн хүснэгтэд «Хөх тэнгэр»-ийн нүдийг `book-5.html` руу холбо (`<td><a href="book-5.html">Хөх тэнгэр</a></td>` — холбоос нь `<td>`-ийн дотор, текст нь яг «Хөх тэнгэр»). Дараа нь `book-5.html`-ийн TODO-г гүйцээж, `h1`-д номын нэр, `dl` дотор Зохиолч, Он, Төлөв гэсэн dt/dd хосыг өгөгдлийн сангийн анхны утгаар бич. Утгаа DBeaver дээр шалга:
   ```sql
   SELECT title, year, borrowed, author_id FROM book WHERE id = 5;
   SELECT name FROM author WHERE id = 3;
   ```
   Хүлээх утга: Зохиолч → `Номин`, Он → `1987`, Төлөв → `Зээлэгдсэн`. `book-5.html` дотор каталог руу буцах `<a href="catalog.html">` холбоос байгаа эсэхийг хөтчөөр хоёр чиглэлд дарж шалга.
4. Ном буцаах гүйлгээг хичээлийн 3B дасгалын дагуу `return-book.sql`-д бич: 8 дугаартай «Цагаан шувуу» буцаж ирлээ. Нэг гүйлгээнд (`BEGIN;` … `COMMIT;`) `book.borrowed`-ыг `FALSE` болгоод, `loan`-оос түүний мөрийг устга. Дараах хоёр асуулгаар шалга: `SELECT COUNT(*) FROM book WHERE borrowed = TRUE;` → 2, `SELECT COUNT(*) FROM loan;` → 2. Үр дүнгээ README-д бич.
5. `README.md` дотор 2A–2C, 3A–3C, 4A, 5A–5B-ийн ажиглалт, таамаглал ба бодит үр дүн, мөрийн тоо, гүйлгээний үр дүнг бичиж, TODO тэмдэглэгээг арилга. `TODO` гэсэн үг үлдвэл шалгалт унана.
6. Зөвхөн дараах файлуудыг тухайн өдрийн хавтаст commit хийж push хий.

```text
catalog.html
book-5.html
return-book.sql
README.md
```

Python 3-аар төслийн үндсэн хавтсаас шалга (эхний удаад `python3 -m pip install html5lib`). Алдаа гарвал засаад дахин ажиллуул.

```bash
python3 tools/pages.py "$folder"
git add "$folder"
git diff --cached --name-only
git commit -m "W12D03 transactions and book detail"
git push -u origin w12-d03
```

`git diff --cached --name-only` нь зөвхөн дээрх файлуудыг `students/YOUR_LOGIN/week12/wednesday/` замаар харуулах ёстой. Өөр файл орсон бол `git restore --staged <файл>` хийж staging-ээс хас.

GitHub → Compare & pull request. Base нь iCode-Academy/fullstack_nippon_2026_fall main, compare нь өөрийн `w12-d03`. Гарчиг — `[W12D03] YOUR_LOGIN — Гүйлгээ ба номын дэлгэрэнгүй хуудас`. Checks → Exercise tests хэсгийг үз. Алдаа гарвал ижил салбарт засвараа push хий. PR холбоосоо iCode-д илгээ.

Шалгагч HTML бүтэц, утга, холбоосыг шалгана. Каталогт Мягмарын дөрвөн зохиолч, 2010 оноос өмнөх номуудыг оноор өсөхөөр харуул. Хуудас бүр doctype, title, h1-тэй байна. Хүснэгтэд thead, tbody ашигла. SQL болон README хоосон эсэхийг шалгана. Багш SQL-ийн зөв байдал, тайлбар, хөтчийн харагдацыг үнэлнэ. Дэлгэцийн зураг болон багийн хувийн холбоосыг зөвхөн LMS-д өг. Нийтийн PR-д хувийн мэдээлэл бүү оруул.

Шалгагчийн хүлээлт:

- `catalog.html` — `thead`-д Нэр, Он; `tbody`-д 2010 оноос өмнөх 5 ном он өсөхөөр (1987 Хөх тэнгэр, 1995 Говийн шөнө, 1998 Цагаан сар, 2001 Цагаан шувуу, 2005 Хөх морь); `ul` дотор 4 зохиолчийн нэр; «Хөх тэнгэр» → `book-5.html`.
- `book-5.html` — `h1` нь «Хөх тэнгэр»; `dl`-д (Зохиолч, Номин), (Он, 1987), (Төлөв, Зээлэгдсэн) гэсэн гурван dt/dd хос; `catalog.html` руу холбоос.
- `id` хуудсанд давхардаж болохгүй; `return-book.sql`, `README.md` хоосон биш, дотор нь `TODO` гэсэн үг байхгүй байна.
