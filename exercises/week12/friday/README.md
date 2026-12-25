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

3. Хуудас бүрээс нөгөө хоёр руу шууд очих харьцангуй холбоос нэм (`catalog.html` ↔ `book-5.html` ↔ `search.html`). Номын мэдээлэл, хайлтын маягт, хүснэгтээ хэвээр хадгал. Хуудас бүрийг validator.w3.org дээр шалга.
4. `join.sql`-д 2A–2E-ийн асуулгыг тайлбартай бич. `README.md` дотор 3A–3C-ийн үр дүн, 4A-ийн засвар, шалгасан холбоосууд. TODO тэмдэглэгээг арилга.
5. Зөвхөн дараах файлуудыг тухайн өдрийн хавтаст commit хийж push хий.

```text
catalog.html
book-5.html
search.html
join.sql
README.md
```

```bash
git add "$folder"
git diff --cached --name-only
git commit -m "W12D05 joins and personal catalog"
git push -u origin w12-d05
```

`git diff --cached --name-only` нь зөвхөн дээрх файлуудыг `students/YOUR_LOGIN/week12/friday/` замаар харуулах ёстой. Өөр файл орсон бол `git restore --staged <файл>` хийж staging-ээс хас.

GitHub → Compare & pull request. Base нь iCode-Academy/fullstack_nippon_2026_fall main, compare нь өөрийн `w12-d05`. Гарчиг — `[W12D05] YOUR_LOGIN — JOIN ба хувийн каталог`. Checks → Exercise tests хэсгийг үз. Алдаа гарвал ижил салбарт засвараа push хий. PR холбоосоо iCode-д илгээ.

Файлуудаа урьдчилан шалгахыг хүсвэл репогийн эх хавтсаас `python3 tools/pages.py friday students/YOUR_LOGIN/week12/friday` ажиллуул (`pip install html5lib` шаардлагатай).

Шалгагч HTML бүтэц, утга, холбоосыг шалгана. Каталогт Мягмарын дөрвөн зохиолч, 2010 оноос өмнөх номуудыг оноор өсөхөөр харуул. Хуудас бүр doctype, title, h1-тэй байна. Хүснэгтэд thead, tbody ашигла. SQL болон README хоосон эсэхийг шалгана. Багш SQL-ийн зөв байдал, тайлбар, хөтчийн харагдацыг үнэлнэ. Дэлгэцийн зураг болон багийн хувийн холбоосыг зөвхөн LMS-д өг. Нийтийн PR-д хувийн мэдээлэл бүү оруул.
