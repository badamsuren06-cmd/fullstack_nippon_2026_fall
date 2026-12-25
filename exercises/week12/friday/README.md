# W12D05 · Баасан — JOIN ба хувийн каталог

[Хичээл](https://java-itpec-web-fullstack.web.app/week-12/05-friday-join-validate-demo.html) · [Эх файлууд](starter/) · [Дадлагын сан](../library-3.sql) · [Ангийн заавар](../../../README.md)

Хичээлийн дугаарласан дасгалуудыг эхлээд хий. Дадлагын сангийн скрипт хүснэгтүүдийг устгаж дахин үүсгэдэг тул зөвхөн тусдаа туршилтын санд ажиллуул.

Хичээлийн асуултууд: [2A–2E](https://java-itpec-web-fullstack.web.app/week-12/05-friday-join-validate-demo.html#join) · [3A–3C](https://java-itpec-web-fullstack.web.app/week-12/05-friday-join-validate-demo.html#group-by) · [4A–4B](https://java-itpec-web-fullstack.web.app/week-12/05-friday-join-validate-demo.html#validate)

1. GitHub дээр fork-оо **Sync fork → Update branch** дар. Өмнөх ажлынхаа `fullstack_nippon_2026_fall` хавтаст Terminal нээж, `YOUR_LOGIN`-ийг GitHub нэрээрээ сольж дараах командуудыг ажиллуул. Шинэ салбар `main`-аас үүсэх тул PR-д зөвхөн энэ өдрийн файлууд орно.

```bash
git switch main
git pull --ff-only origin main
git switch -c w12-d05
folder=students/YOUR_LOGIN/week12/friday
mkdir -p "$folder"
cp exercises/week12/friday/starter/* "$folder/"
```

2. Өмнөх өдрүүдийн `catalog.html`, `book-5.html`, `search.html`-г хуул. Пүрэвийн PR нэгтгэгдсэн бол шинэчилсэн `main`-аас, нээлттэй хэвээр бол өөрийн `w12-d04` салбараас авна.

```bash
thursday=students/YOUR_LOGIN/week12/thursday
for f in catalog.html book-5.html search.html; do
  if [ -f "$thursday/$f" ]; then
    cp "$thursday/$f" "$folder/$f"
  elif git cat-file -e "w12-d04:$thursday/$f" 2>/dev/null; then
    git show "w12-d04:$thursday/$f" > "$folder/$f"
  else
    echo "$f олдсонгүй — Пүрэвийн салбарын нэр (w12-d04) болон YOUR_LOGIN-оо шалга"
  fi
done
```

3. Хуудас бүрээс нөгөө хоёр руу шууд очих харьцангуй холбоос нэм (`catalog.html` ↔ `book-5.html` ↔ `search.html`). Номын мэдээлэл, хайлтын маягт, хүснэгтээ хэвээр хадгал. Жишээ нь `catalog.html`-ийн `header` дотор:
   ```html
   <p><a href="search.html">Ном хайх</a> · <a href="book-5.html">Хөх тэнгэр</a></p>
   ```
   `book-5.html`-д `catalog.html` ба `search.html` руу, `search.html`-д `catalog.html` ба `book-5.html` руу холбоос байна. Холбоос бүр харагдах тексттэй байх ёстой. Хуудас бүрийг validator.w3.org дээр шалгаж, 0 error болго.
4. `join.sql`-д 2A–2E-ийн асуулгыг тайлбартай бич — асуулга бүрийн дээр `-- 2A: ...` гэж юу асуусныг бич. Санамж:
   - 2A, 2C — `FROM book JOIN author ON book.author_id = author.id`; 2A-д `WHERE book.year < 2000 ORDER BY book.year`; 2C-д `WHERE author.name = 'Ганбат' ORDER BY book.year`.
   - 2B — Лхагвын `book-5.html`-ийн хоёр асуулгыг нэг JOIN болго: `book.title, book.year, book.borrowed, author.name` ба `WHERE book.id = 5`.
   - 2D — `ON`-гүй `JOIN`-ыг туршиж, алдааны мессежийг README-д бич.
   - 2E — `FROM loan` дээр `JOIN book ON loan.book_id = book.id JOIN member ON loan.member_id = member.id`, `ORDER BY member.name, book.title`.
   Хүлээх үр дүн: 2A — 3 мөр (1987 Хөх тэнгэр / Номин, 1995 Говийн шөнө / Номин, 1998 Цагаан сар / Ганбат); 2C — Ганбатын 3 ном (Цагаан сар, Цагаан шувуу, Говийн зам); 2E — 3 мөр (Дорж 2, Оюун 1). `README.md` дотор 3A–3C-ийн үр дүн (3A — 4 зохиолч: Болд 2, Ганбат 3, Номин 3, Сараа 2; 3B — 3 мөр, Болд гарахгүй; 3C — index), 4A-ийн дөрвөн засвар, 2D-ийн алдаа, шалгасан холбоосууд. TODO тэмдэглэгээг арилга. `TODO` гэсэн үг үлдвэл шалгалт унана.
5. Зөвхөн дараах файлуудыг тухайн өдрийн хавтаст commit хийж push хий.

```text
catalog.html
book-5.html
search.html
join.sql
README.md
```

Python 3-аар төслийн үндсэн хавтсаас шалга (эхний удаад `python3 -m pip install html5lib`). Алдаа гарвал засаад дахин ажиллуул.

```bash
python3 tools/pages.py "$folder"
git add "$folder"
git diff --cached --name-only
git commit -m "W12D05 joins and personal catalog"
git push -u origin w12-d05
```

`git diff --cached --name-only` нь зөвхөн дээрх файлуудыг `students/YOUR_LOGIN/week12/friday/` замаар харуулах ёстой. Өөр файл орсон бол `git restore --staged <файл>` хийж staging-ээс хас.

GitHub → Compare & pull request. Base нь iCode-Academy/fullstack_nippon_2026_fall main, compare нь өөрийн `w12-d05`. Гарчиг — `[W12D05] YOUR_LOGIN — JOIN ба хувийн каталог`. Checks → Exercise tests хэсгийг үз. Алдаа гарвал ижил салбарт засвараа push хий. PR холбоосоо iCode-д илгээ.

Шалгагч HTML бүтэц, утга, холбоосыг шалгана. Каталогт Мягмарын дөрвөн зохиолч, 2010 оноос өмнөх номуудыг оноор өсөхөөр харуул. Хуудас бүр doctype, title, h1-тэй байна. Хүснэгтэд thead, tbody ашигла. SQL болон README хоосон эсэхийг шалгана. Багш SQL-ийн зөв байдал, тайлбар, хөтчийн харагдацыг үнэлнэ. Дэлгэцийн зураг болон багийн хувийн холбоосыг зөвхөн LMS-д өг. Нийтийн PR-д хувийн мэдээлэл бүү оруул.

Шалгагчийн хүлээлт:

- `catalog.html` — 2010 оноос өмнөх номууд он өсөхөөр (Нэр, Он), 4 зохиолчийн жагсаалт, «Хөх тэнгэр» → `book-5.html`, `search.html` руу холбоос.
- `book-5.html` — `h1` «Хөх тэнгэр», (Зохиолч, Номин), (Он, 1987), (Төлөв, Зээлэгдсэн), `catalog.html` ба `search.html` руу холбоос.
- `search.html` — `catalog.html` ба `book-5.html` руу холбоос; хайлтын form (title, author, status) ба (В) хүснэгт («Цагаан сар» 1998, «Цагаан шувуу» 2001) хэвээр.
- `id` хуудсанд давхардаж болохгүй; `join.sql`, `README.md` хоосон биш, дотор нь `TODO` гэсэн үг байхгүй байна.
