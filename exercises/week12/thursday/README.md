# W12D04 · Пүрэв — Бүртгэлийн маягт ба номын хайлт

[Хичээл](https://java-itpec-web-fullstack.web.app/week-12/04-thursday-home-sql-traces-form.html) · [Эх файлууд](starter/) · [Дадлагын сан](../library-3.sql) · [Ангийн заавар](../../../README.md)

Хичээлийн дугаарласан дасгалуудыг эхлээд хий. Дадлагын сангийн скрипт хүснэгтүүдийг устгаж дахин үүсгэдэг тул зөвхөн тусдаа туршилтын санд ажиллуул.

Хичээлийн асуултууд: [2A–2D](https://java-itpec-web-fullstack.web.app/week-12/04-thursday-home-sql-traces-form.html#traces) · [3A–3D](https://java-itpec-web-fullstack.web.app/week-12/04-thursday-home-sql-traces-form.html#red-queries) · [4A–4C](https://java-itpec-web-fullstack.web.app/week-12/04-thursday-home-sql-traces-form.html#html-form) · [Гэрийн даалгавар (ГД 1–4)](https://java-itpec-web-fullstack.web.app/week-12/04-thursday-home-sql-traces-form.html#homework)

1. GitHub дээр fork-оо **Sync fork → Update branch** дар. Өмнөх ажлынхаа `fullstack_nippon_2026_fall` хавтаст Terminal нээж, `YOUR_LOGIN`-ийг GitHub нэрээрээ сольж дараах командуудыг ажиллуул. Шинэ салбар `main`-аас үүсэх тул PR-д зөвхөн энэ өдрийн файлууд орно.

```bash
git switch main
git pull --ff-only origin main
git switch -c w12-d04
folder=students/YOUR_LOGIN/week12/thursday
mkdir -p "$folder"
cp exercises/week12/thursday/starter/* "$folder/"
```

2. Лхагвын `catalog.html`, `book-5.html`-г хуул. Лхагвын PR нэгтгэгдсэн бол шинэчилсэн `main`-аас, нээлттэй хэвээр бол өөрийн `w12-d03` салбараас авна.

```bash
wednesday=students/YOUR_LOGIN/week12/wednesday
for f in catalog.html book-5.html; do
  if [ -f "$wednesday/$f" ]; then
    cp "$wednesday/$f" "$folder/$f"
  elif git cat-file -e "w12-d03:$wednesday/$f" 2>/dev/null; then
    git show "w12-d03:$wednesday/$f" > "$folder/$f"
  else
    echo "$f олдсонгүй — Лхагвын салбарын нэр (w12-d03) болон YOUR_LOGIN-оо шалга"
  fi
done
```

3. `member-form.html` эх файлд байхгүй — хичээлийн 4A дасгалын дагуу өөрөө үүсгэ. `<!DOCTYPE html>`, `lang`, `charset`, `h1`-тэй, `method="get"` (`action` бичихгүй) нэг form дотор `name` ба `phone` гэсэн текст талбар, label бүр тохирох `for`/`id`-тай, `button type="submit"`-той байна. 4A–4B-ийн туршилтаар түр өөрчилсөн талбаруудаа эцэст нь зөв болгож сэргээ.
4. `catalog.html`-д `<a href="search.html">Ном хайх</a>` холбоос нэм. `search.html`-ийн хайлтын form-д `title`, `author`, `status` талбарыг хичээлийн дарааллаар оруул: `author` select эхлээд «Бүгд» (`value=""`), дараа нь зохиолчид `id`-аар өсөх дарааллаар (`value` нь `id`); `status` select «Бүгд» (`""`), «Байгаа» (`available`), «Зээлэгдсэн» (`borrowed`). Хоёр хуудасны form нь GET, `action` бичихгүй, label бүр тохирох id-тай, илгээх button-той байна. Хайлтын (В) үр дүнг Нэр, Он баганатай хүснэгтээр харуул. Каталог руу буцах холбоос нэм.
5. `search.sql`-д А, Б, В, Г болон өөрийн хайлтын асуулга бүрийн дээр хаягийг тайлбараар бич. `README.md` дотор 2A–2D, 3A–3D, 4A–4C-ийн ажиглалт, өөрийн хайлтын үр дүн. Тестийн алдаа болон хувийн холбоосоо зөвхөн LMS-д өг. TODO тэмдэглэгээг арилга.
6. Зөвхөн дараах файлуудыг тухайн өдрийн хавтаст commit хийж push хий.

```text
catalog.html
book-5.html
member-form.html
search.html
search.sql
README.md
```

```bash
git add "$folder"
git diff --cached --name-only
git commit -m "W12D04 registration form and book search"
git push -u origin w12-d04
```

`git diff --cached --name-only` нь зөвхөн дээрх файлуудыг `students/YOUR_LOGIN/week12/thursday/` замаар харуулах ёстой. Өөр файл орсон бол `git restore --staged <файл>` хийж staging-ээс хас.

GitHub → Compare & pull request. Base нь iCode-Academy/fullstack_nippon_2026_fall main, compare нь өөрийн `w12-d04`. Гарчиг — `[W12D04] YOUR_LOGIN — Бүртгэлийн маягт ба номын хайлт`. Checks → Exercise tests хэсгийг үз. Алдаа гарвал ижил салбарт засвараа push хий. PR холбоосоо iCode-д илгээ. Пүрэвийн хоёр илгээх талбарт ижил PR-ын холбоосоо оруул. Гэрийн даалгаврын хугацаа 23:59.

Файлуудаа урьдчилан шалгахыг хүсвэл репогийн эх хавтсаас `python3 tools/pages.py thursday students/YOUR_LOGIN/week12/thursday` ажиллуул (`pip install html5lib` шаардлагатай).

Шалгагч HTML бүтэц, утга, холбоосыг шалгана. Каталогт Мягмарын дөрвөн зохиолч, 2010 оноос өмнөх номуудыг оноор өсөхөөр харуул. Хуудас бүр doctype, title, h1-тэй байна. Хүснэгтэд thead, tbody ашигла. SQL болон README хоосон эсэхийг шалгана. Багш SQL-ийн зөв байдал, тайлбар, хөтчийн харагдацыг үнэлнэ. Дэлгэцийн зураг болон багийн хувийн холбоосыг зөвхөн LMS-д өг. Нийтийн PR-д хувийн мэдээлэл бүү оруул.
