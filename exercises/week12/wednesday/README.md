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

3. Хөх тэнгэрийн нэрийг `catalog.html`-ийн хүснэгтээс `book-5.html` руу холбо. Эх файлд байгаа `book-5.html`-ийн TODO-г гүйцээж, h1-д номын нэр, `dl` дотор Зохиолч, Он, Төлөв гэсэн dt/dd хосыг өгөгдлийн сангийн анхны утгаар бич. Каталог руу буцах холбоосоо шалга.
4. Ном буцаах гүйлгээг хичээлийн дагуу бич. `README.md` дотор 2A–2C, 3A, 3C, 4A-ийн ажиглалт, мөрийн тоо, гүйлгээний үр дүн. TODO тэмдэглэгээг арилга.
5. Зөвхөн дараах файлуудыг тухайн өдрийн хавтаст commit хийж push хий.

```text
catalog.html
book-5.html
return-book.sql
README.md
```

```bash
git add "$folder"
git diff --cached --name-only
git commit -m "W12D03 transactions and book detail"
git push -u origin w12-d03
```

`git diff --cached --name-only` нь зөвхөн дээрх файлуудыг `students/YOUR_LOGIN/week12/wednesday/` замаар харуулах ёстой. Өөр файл орсон бол `git restore --staged <файл>` хийж staging-ээс хас.

GitHub → Compare & pull request. Base нь iCode-Academy/fullstack_nippon_2026_fall main, compare нь өөрийн `w12-d03`. Гарчиг — `[W12D03] YOUR_LOGIN — Гүйлгээ ба номын дэлгэрэнгүй хуудас`. Checks → Exercise tests хэсгийг үз. Алдаа гарвал ижил салбарт засвараа push хий. PR холбоосоо iCode-д илгээ.

Файлуудаа урьдчилан шалгахыг хүсвэл репогийн эх хавтсаас `python3 tools/pages.py wednesday students/YOUR_LOGIN/week12/wednesday` ажиллуул (`pip install html5lib` шаардлагатай).

Шалгагч HTML бүтэц, утга, холбоосыг шалгана. Каталогт Мягмарын дөрвөн зохиолч, 2010 оноос өмнөх номуудыг оноор өсөхөөр харуул. Хуудас бүр doctype, title, h1-тэй байна. Хүснэгтэд thead, tbody ашигла. SQL болон README хоосон эсэхийг шалгана. Багш SQL-ийн зөв байдал, тайлбар, хөтчийн харагдацыг үнэлнэ. Дэлгэцийн зураг болон багийн хувийн холбоосыг зөвхөн LMS-д өг. Нийтийн PR-д хувийн мэдээлэл бүү оруул.
