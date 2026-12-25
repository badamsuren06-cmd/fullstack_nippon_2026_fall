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

3. `member-form.html` эх файлд байхгүй — хичээлийн 4A дасгалын дагуу өөрөө үүсгэ. `<!DOCTYPE html>`, `lang`, `charset`, `h1`-тэй, `method="get"` (`action` бичихгүй) нэг form дотор `name` ба `phone` гэсэн текст талбар, label бүр тохирох `for`/`id`-тай, `button type="submit"`-той байна. Эхлэх жишээ:
   ```html
   <form method="get">
     <label for="name">Нэр</label>
     <input type="text" id="name" name="name">
     <label for="phone">Утас</label>
     <input type="text" id="phone" name="phone">
     <button type="submit">Бүртгэх</button>
   </form>
   ```
   `name` талбарын `name` нь `name`, утасных нь `phone` байх ёстой; `id` нь өөрийн `label`-ийн `for`-той таарна. 4A–4B-ийн туршилтаар түр өөрчилсөн талбаруудаа эцэст нь зөв болгож сэргээ.
4. `catalog.html`-д `<a href="search.html">Ном хайх</a>` холбоос нэм. `search.html`-ийн хайлтын form-д `title`, `author`, `status` талбарыг хичээлийн дарааллаар оруул: `title` нь текст талбар; `author` select эхлээд «Бүгд» (`value=""`), дараа нь зохиолчид `id`-аар өсөх дарааллаар (`value` нь `id`) — Ганбат (1), Сараа (2), Номин (3), Болд (4); `status` select «Бүгд» (`""`), «Байгаа» (`available`), «Зээлэгдсэн» (`borrowed`). Хоёр хуудасны form нь GET, `action` бичихгүй, label бүр тохирох id-тай, илгээх button-той байна. Хайлтын (В) үр дүнг Нэр, Он баганатай хүснэгтээр харуул. (В) асуулгын үр дүнг DBeaver дээр шалга:
   ```sql
   SELECT title, year FROM book WHERE title LIKE 'Цагаан%' AND author_id = 1 ORDER BY year;
   ```
   → «Цагаан сар» 1998, «Цагаан шувуу» 2001. Хүснэгтийн `thead`-д Нэр, Он, `tbody`-д эдгээр хоёр мөр он өсөхөөр байна. `search.html` дээр каталог руу буцах холбоос нэм.
5. `search.sql`-д А, Б, В, Г болон өөрийн хайлтын асуулга бүрийн дээр хаягийг тайлбараар бич. Дүрэм: хоосон талбар — нөхцөлгүй; үр дүн үргэлж `ORDER BY year`; сонгох багана `title, year`; хайлт `LIKE 'Эхлэл%'` (том жижиг үсэг ялгана). Жишээ нь:
   ```sql
   -- ?title=Говийн&author=&status=
   SELECT title, year FROM book WHERE title LIKE 'Говийн%' ORDER BY year;
   ```
   Хүлээх мөрийн тоо: (А) 2, (Б) 1, (В) 2, (Г) 1. `README.md` дотор 2A–2D, 3A–3D, 4A–4C-ийн ажиглалт, ГД 4-ийн өөрийн хайлтын хаяг ба үр дүн, тестийн буруу асуултууд. Тестийн алдаа болон хувийн холбоосоо зөвхөн LMS-д өг. TODO тэмдэглэгээг арилга. `TODO` гэсэн үг үлдвэл шалгалт унана.
6. Зөвхөн дараах файлуудыг тухайн өдрийн хавтаст commit хийж push хий.

```text
catalog.html
book-5.html
member-form.html
search.html
search.sql
README.md
```

Python 3-аар төслийн үндсэн хавтсаас шалга (эхний удаад `python3 -m pip install html5lib`). Алдаа гарвал засаад дахин ажиллуул.

```bash
python3 tools/pages.py "$folder"
git add "$folder"
git diff --cached --name-only
git commit -m "W12D04 registration form and book search"
git push -u origin w12-d04
```

`git diff --cached --name-only` нь зөвхөн дээрх файлуудыг `students/YOUR_LOGIN/week12/thursday/` замаар харуулах ёстой. Өөр файл орсон бол `git restore --staged <файл>` хийж staging-ээс хас.

GitHub → Compare & pull request. Base нь iCode-Academy/fullstack_nippon_2026_fall main, compare нь өөрийн `w12-d04`. Гарчиг — `[W12D04] YOUR_LOGIN — Бүртгэлийн маягт ба номын хайлт`. Checks → Exercise tests хэсгийг үз. Алдаа гарвал ижил салбарт засвараа push хий. PR холбоосоо iCode-д илгээ. Пүрэвийн хоёр илгээх талбарт ижил PR-ын холбоосоо оруул. Гэрийн даалгаврын хугацаа 23:59.

Шалгагч HTML бүтэц, утга, холбоосыг шалгана. Каталогт Мягмарын дөрвөн зохиолч, 2010 оноос өмнөх номуудыг оноор өсөхөөр харуул. Хуудас бүр doctype, title, h1-тэй байна. Хүснэгтэд thead, tbody ашигла. SQL болон README хоосон эсэхийг шалгана. Багш SQL-ийн зөв байдал, тайлбар, хөтчийн харагдацыг үнэлнэ. Дэлгэцийн зураг болон багийн хувийн холбоосыг зөвхөн LMS-д өг. Нийтийн PR-д хувийн мэдээлэл бүү оруул.

Шалгагчийн хүлээлт:

- `member-form.html` — нэг `<form method="get">` (`action` байхгүй), `name` ба `phone` гэсэн текст `input`, label бүр тохирох `for`/`id`-тэй, `<button type="submit">`.
- `search.html` — `catalog.html` руу холбоос; нэг form дотор `title` текст талбар, `author` select-ийн сонголтууд яг «Бүгд» (""), Ганбат (1), Сараа (2), Номин (3), Болд (4) дарааллаар; `status` select «Бүгд» (""), «Байгаа» (`available`), «Зээлэгдсэн» (`borrowed`); `thead`-д Нэр, Он; `tbody`-д «Цагаан сар» 1998, «Цагаан шувуу» 2001.
- `catalog.html` — `search.html` руу холбоос; номын хүснэгт болон зохиолчдын жагсаалт хэвээр.
- `id` хуудсанд давхардаж болохгүй; `search.sql`, `README.md` хоосон биш, дотор нь `TODO` гэсэн үг байхгүй байна.
