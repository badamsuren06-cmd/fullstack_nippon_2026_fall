# W12D02 · Номын сангийн каталог · 2026-12-22

Мягмар гарагийн эхний PR. SQL асуулгын үр дүнг HTML хүснэгтээр үзүүлнэ.
Хүн бүр өөрийн fork дээр ажиллана. Нийтийн санд хувийн мэдээлэл, нууц үг оруулахгүй.

## Багийн PR ба хувийн PR

[Багийн ажлын зааврын 4–5-р хэсгийг үз](../TEAM.md). Даваа гарагт өөртөө оноосон хүснэгтээ багийн репод тусдаа PR-аар илгээ. Тэр PR-ын холбоосыг доорх хувийн README-д бич. Хувийн холбоосыг зөвхөн LMS-д өг. Доорх алхмуудыг ангийн fork дээр хийж, ангийн PR-ын URL-ыг iCode-д өгнө.

## 1. Бэлтгэл

[Ангийн санг](https://github.com/iCode-Academy/fullstack_nippon_2026_fall) нэг удаа Fork хий.
Өмнө нь fork хийсэн бол GitHub дээр өөрийн сангийн Sync fork → Update branch дар.
Анх удаа бол YOUR_LOGIN-ийг өөрийн GitHub нэрээр солиод Terminal эсвэл Git Bash дээр ажиллуул.

```bash
mkdir -p ~/Desktop/student_exercises
git clone https://github.com/YOUR_LOGIN/fullstack_nippon_2026_fall.git ~/Desktop/student_exercises/fullstack_nippon_2026_fall
```

Өмнөх ажлаа хадгал. Дараах командыг нэг нэгээр ажиллуул. YOUR_LOGIN-ийг заавал солино.

```bash
cd ~/Desktop/student_exercises/fullstack_nippon_2026_fall
git switch main
git pull --ff-only origin main
git switch -c w12_d02_catalog
folder=students/YOUR_LOGIN/week12/tuesday
mkdir -p "$folder"
cp exercises/week12/tuesday/starter/* "$folder/"
```

## 2. Гурван файл

1. DBeaver дээр хоосон туршилтын PostgreSQL сан үүсгэ. [library.sql](library.sql) файлыг нэг удаа ажиллуул. 4 зохиолч, 10 ном орсныг шалга. Энэ файлыг өөрийн хавтсанд хуулахгүй.
2. **queries.sql** — book хүснэгтээс 2010 оноос өмнөх номын title, year хоёр баганыг оноор өсөх дарааллаар авах нэг SELECT бич. Он нь NULL бол яах вэ? Эхлээд таамагла, дараа нь ажиллуул.
3. **catalog.html** — Зохиолчдын нэрийг цагаан толгойн дарааллаар жагсаа. Асуулгынхаа үр дүнг хүснэгтэд нэг ном тутамд нэг мөрөөр оруул. Хөтчөөр нээж DBeaver-ийн үр дүнтэй тулга.
4. **README.md** — Өдрийн хичээлийн 3B, 3D, 4B, 4C, 6B-ийн ажиглалт болон шалгасан үр дүнгээ бич. TODO-г арилга. Дэлгэцийн зураг, багийн PR холбоосоо LMS-д тусад нь өг.

## 3. Шалгах ба илгээх

Python 3-аар төслийн үндсэн хавтсаас шалга. Алдаа гарвал засаад дахин ажиллуул.

```bash
python3 tools/week12.py "$folder"
git add "$folder"
git diff --cached --name-only
git commit -m "W12D02 library catalog"
git push -u origin w12_d02_catalog
```

Зөвхөн өөрийн гурван файл байгаа эсэхийг commit хийхээс өмнө шалга.
GitHub → Compare & pull request. Base нь iCode-Academy/fullstack_nippon_2026_fall main,
compare нь өөрийн w12_d02_catalog. Гарчиг — [W12D02] YOUR_LOGIN — Library catalog.
Checks → Exercise tests хэсгийг шалга. Засвараа ижил branch дээр commit, push хий.
PR-ын холбоосыг iCode-д илгээ. Багш нэгтгэнэ.

Шалгагч SQLite дээр энгийн SELECT-ийн үр дүнг харьцуулна. PostgreSQL дээр заавал турш.
README-ийн тайлбар, жагсаалтын эрэмбэ, дэлгэцийн зургийг багш хянана.
