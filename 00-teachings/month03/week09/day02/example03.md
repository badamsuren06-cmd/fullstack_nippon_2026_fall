# Дасгал: `Learner` ба `CourseRoster` — Жагсаалт шүүх (`ArrayList` буцаах) ба ухрах давталтаар элемент устгах

## 🎯 Зорилго
Энэ дасгалаар та `ArrayList` доторх объектуудыг нөхцөлөөр шүүж **шинэ `ArrayList` үүсгэн буцаах**, мөн жагсаалтаас олон элементийг алгасахгүйгээр устгахын тулд **хойноос нь урагш чиглэсэн `for` давталт (`i = size() - 1` → `0`)** ашиглах арга барилыг эзэмшинэ.

---

## 📋 Шаардлага ба Үзүүлэлтүүд

### 1. Эхний класс: `Learner` (Суралцагч)
Энэ класс нь нэг суралцагчийн нэр болон шалгалтын оноог хадгална.

* **Талбарууд (`Fields`):**
  * `private String name;` — Суралцагчийн нэр
  * `private int score;` — Шалгалтын оноо (`0–100`)
* **Байгуулагч (`Constructor`):**
  * `public Learner(String name, int score)` — Хоёр талбарт анхны утгуудыг онооно.
* **Методууд (`Methods`):**
  * `public String getName()` — Суралцагчийн нэрийг буцаана.
  * `public int getScore()` — Шалгалтын оноог буцаана.

---

### 2. Хоёр дахь класс: `CourseRoster` (Сургалтын бүртгэл)
Энэ класс нь `Learner` объектуудын жагсаалтыг удирдана (`java.util.ArrayList`-ийг импортлоно).

* **Талбар (`Field`):**
  * `private ArrayList<Learner> learners;`
* **Байгуулагч (`Constructor`):**
  * `public CourseRoster()` — `learners` жагсаалтыг хоосон `ArrayList` болгож эхлүүлнэ.
* **Методууд (`Methods`):**

| Метод | Тайлбар ба Логик | Буцах утга |
| :--- | :--- | :--- |
| `public void addLearner(Learner l)` | Хэрэв `l != null` бол `learners` жагсаалтад нэмнэ. | `void` |
| `public ArrayList<Learner> getPassedLearners()` | 1. `ArrayList<Learner> passed = new ArrayList<>();` шинэ жагсаалт үүсгэнэ.<br>2. `for (Learner l : learners)` давталтаар суралцагч бүрийг шалгана.<br>3. Хэрэв `l.getScore() >= 60` бол `passed.add(l)` хийнэ.<br>4. Шинэ `passed` жагсаалтыг буцаана (үндсэн `learners` жагсаалт өөрчлөгдөхгүй). | `ArrayList<Learner>` |
| `public void removeFailedLearners()` | 1. `for (int i = learners.size() - 1; i >= 0; i--)` давталтаар жагсаалтын сүүлээс эхлэн шалгана.<br>2. Хэрэв `learners.get(i).getScore() < 60` бол `learners.remove(i);` дуудаж устгана. | `void` |

---

## ⚠️ Анхаарах зүйлс (Чухал дүрэм)

1. **Яагаад ухрах давталт (`i--`) ашиглах вэ?**
   * Хэрэв `i = 0`-ээс эхэлж `learners.remove(i)` дуудвал `0`-р элемент устаж, `1`-р элемент `0`-р байрлал руу зүүн тийш шилжинэ. Дараагийн алхамд `i` нь `1` болох тул шилжиж орж ирсэн элементийг **алгасаж орхидог**.
   * Харин сүүлээс нь буюу `learners.size() - 1`-ээс `0` хүртэл ухарч устгавал өмнөх индексүүд огт хөдлөхгүй тул бүх элементийг бүрэн шалгаж устгаж чадна.
2. **Шүүх (Filtering) ба Устгах (Mutating)-ийн ялгаа:**
   * `getPassedLearners()` нь үндсэн жагсаалтыг хэвээр үлдээж, зөвхөн тэнцсэн сурагчдыг багтаасан **шинэ жагсаалт** буцаана.
   * Харин `removeFailedLearners()` нь үндсэн `learners` жагсаалтаас унасан сурагчдыг бүрмөсөн устгана.

---

## 💻 Starter Code

### `Learner.java`
```java
public class Learner {
    private String name;
    private int score;

    public Learner(String name, int score) {
        // TODO 1: Талбаруудад утга онооно уу
    }

    public String getName() {
        // TODO 2: name-ийг буцаана уу
        return null;
    }

    public int getScore() {
        // TODO 3: score-ийг буцаана уу
        return 0;
    }
}


import java.util.ArrayList;

public class CourseRoster {
    private ArrayList<Learner> learners;

    public CourseRoster() {
        // TODO 1: learners жагсаалтыг үүсгэнэ үү
    }

    public void addLearner(Learner l) {
        // TODO 2: l != null бол жагсаалтад нэмнэ үү
    }

    public ArrayList<Learner> getPassedLearners() {
        // TODO 3: score >= 60 байх суралцагчдыг шинэ ArrayList-д цуглуулж буцаана уу
        return new ArrayList<>();
    }

    public void removeFailedLearners() {
        // TODO 4: Хойноос нь урагш чиглэсэн for давталтаар score < 60 байх
        // суралцагчдыг learners.remove(i) ашиглан устгана уу
    }
}


import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import org.junit.jupiter.api.Test;

public class CourseRosterTest {
    @Test
    public void testFilterAndRemoveFailed() {
        CourseRoster roster = new CourseRoster();
        roster.addLearner(new Learner("Ану", 85));
        roster.addLearner(new Learner("Болд", 45));
        roster.addLearner(new Learner("Сараа", 60));

        ArrayList<Learner> passed = roster.getPassedLearners();
        assertEquals(2, passed.size());

        roster.removeFailedLearners();
        assertEquals(2, roster.getPassedLearners().size());
    }

    @Test
    public void testConsecutiveFailedLearnersRemoved() {
        CourseRoster roster = new CourseRoster();
        roster.addLearner(new Learner("Дорж", 30));
        roster.addLearner(new Learner("Тэмүүлэн", 40));
        roster.addLearner(new Learner("Номин", 95));

        roster.removeFailedLearners();
        ArrayList<Learner> remaining = roster.getPassedLearners();
        assertEquals(1, remaining.size());
        assertEquals("Номин", remaining.get(0).getName());
    }
}
```
