# W12D01 · Даваа — Номын сангийн өгөгдлийн сан

Өнөөдөр зохиолч, номын хамаарлыг хүснэгтээр илэрхийлж, кафе төслийн CSV файлыг PostgreSQL руу оруулна. Маргааш номын каталогоо хийнэ.

## 1. Ажлын хавтсаа бэлд

Багшийн ангийн репог нэг удаа **Fork** хийж өөрийн fork-оо компьютертээ тат. Өмнө нь татсан бол GitHub дээр **Sync fork → Update branch** дар. Хадгалаагүй өөрчлөлтгүй үед репогийн үндсэн хавтсаас ажиллуул. YOUR_LOGIN-ийг GitHub нэрээрээ солино.

```bash
git switch main
git pull --ff-only origin main
git switch -c w12_d01_library
folder=students/YOUR_LOGIN/week12/monday
mkdir -p "$folder"
cp exercises/week12/monday/starter/* "$folder/"
```

## 2. PostgreSQL ба DBeaver

1. PostgreSQL 16 болон DBeaver суулга. DBeaver дээр PostgreSQL холболт үүсгээд зөвхөн туршилтын хоосон library сан сонго. Скриптүүд хуучин хүснэгтийг устгадаг.
2. SELECT version(); ажиллуул. Зөвхөн үр дүнгийн хэсгийг version.png гэж хадгал. Репо нийтэд нээлттэй тул нууц үг, хувийн мэдээлэл бүү оруул.
3. 4A — author, book хүснэгтийн багана, PK, FK-г зурж, FK-аас PK руу сум тат. Зургаа erd.png гэж хадгал.
4. Хуулсан library.sql доторх хоёр даалгаврыг гүйцэтгэ. Файлыг бүхэлд нь ажиллуул. Хоёр зохиолч, заасан дарааллаар гурван ном, бүгд зээлэгдээгүй эсэхийг шалга.
5. 5D — Автоматаар хадгалах горимд дараах мөрүүдийг нэг нэгээр нь турш. Эхлээд үр дүнг таамагла. README.md-д бодит үр дүнгээ тайлбарла. Эдгээр командыг library.sql-д бүү нэм.

```sql
INSERT INTO book (title, author_id) VALUES ('Туршилт', 999);
INSERT INTO book (author_id) VALUES (1);
INSERT INTO book (title, year, author_id) VALUES ('Тал нутаг', 2020, 2) RETURNING id;
```

## 3. CSV импорт

sales.sql-д sale хүснэгтээ тодорхойлж ажиллуул. DBeaver дээр sale → Import Data → CSV → [sales.csv](sales.csv) сонго. Толгой мөргүй, UTF-8, таслалаар тусгаарласан гурван баганыг customer_type, name, minutes-тэй тааруул. id автоматаар үүснэ.

4 мөр, нийт 10 минут болсон эсэхийг шалга. Минутын буурах дарааллаар эрэмбэл. -5 минуттай мөр нэмэхэд алдаа гарах ёстой. Импорт болон алдаа өгөх командыг файлд тайлбар хэвээр үлдээ. Автомат шалгалт өөрөө CSV-г оруулна.

## 4. Багийн ажил ба PR

Багийн тусдаа репод sql/ хавтас бэлдэж, хариуцах хүснэгтээрээ issue нээж өөртөө оноо. README.md-ийн TODO бүрийг бөглө. Хувийн холбоосыг зөвхөн LMS-д өгч, энд LMS-д өгсөн гэж тэмдэглэ.

Дээрх терминалдаа Python 3, Docker ашиглан шалга. Docker байхгүй бол GitHub дээрх шалгалтыг хар.

```bash
python3 tools/monday.py "$folder"
git add "$folder"
git diff --cached --name-only
git commit -m "W12D01 library and sales"
git push -u origin w12_d01_library
```

Зөвхөн library.sql, sales.sql, README.md, version.png, erd.png гэсэн таван файл илгээ. Зураг тус бүр 2 MiB, бусад файл тус бүр 64 KiB хүртэл байна.

GitHub → Compare & pull request → iCode-Academy/fullstack_nippon_2026_fall-ийн main руу **[W12D01] YOUR_LOGIN - Library** нэртэй PR нээ. Exercise tests унавал засвараа ижил салбарт commit хийгээд git push ажиллуул. PR холбоосоо LMS-д оруул. Багш зураг, тайлбар, хүснэгтийн бүтцийг хянаж нэгтгэнэ.
