# Дасгал: `WaitingLine` — Дарааллын бүтэц (FIFO Queue) ба Массив шилжүүлэлт

## 🎯 Зорилго
Энэ дасгалаар та тогтмол урттай массив (`String[]`) ашиглан **FIFO (First-In, First-Out — Түрүүлж ирсэн нь түрүүлж үйлчлүүлэх)** зарчмаар ажилладаг дарааллын бүтцийг `java.util.ArrayList` болон бусад бэлэн сан ашиглахгүйгээр өөрөө бүтээнэ.

---

## 📋 Шаардлага ба Үзүүлэлтүүд

### 1. Талбарууд (`Fields`)
* `private String[] queue;` — Дараалалд зогсож буй хүмүүсийн нэрсийг хадгалах тогтмол урттай массив.
* `private int count;` — Одоогоор дараалалд хэдэн хүн байгааг хянах тоолуур (`queue.length`-ээс тусдаа утга).

### 2. Байгуулагч (`Constructor`)
* `public WaitingLine(int maxCapacity)`
  * `maxCapacity` урттай `queue` массивыг үүсгэж, `count = 0` болгож эхлүүлнэ.
  * *(Нэмэлт хамгаалалт)*: Хэрэв `maxCapacity <= 0` орж ирвэл анхдагчаар `1` эсвэл `5` урттай үүсгэхээр сайжруулж болно.

### 3. Методууд (`Methods`)

| Метод | Тайлбар ба Логик | Буцах утга |
| :--- | :--- | :--- |
| `public boolean join(String name)` | Хэрэв `name != null` (мөн хоосон текст биш) БА дараалал дүүрээгүй (`count < queue.length`) бол `queue[count]` байрлалд нэрийг нэмж `count`-ийг 1-ээр өсгөнө. | Амжилттай нэмбэл `true`, дүүрсэн эсвэл буруу утга бол `false`. |
| `public String serveNext()` | Дарааллын хамгийн эхэнд (`queue[0]`) байгаа хүнийг гаргаж үйлчилнэ.<br>1. Хэрэв `count == 0` бол `null` буцаана.<br>2. `queue[0]`-ийг түр хувьсагчид хадгална.<br>3. Үлдсэн бүх элементийг **зүүн тийш 1 байрлал** шилжүүлнэ (`queue[i] = queue[i + 1]`).<br>4. Сүүлийн хуучин нүдийг `queue[count - 1] = null` болгож цэвэрлэнэ (санах ойн илүүдэл заалт үлдээхгүйн тулд).<br>5. `count`-ийг 1-ээр бууруулна. | Үйлчлүүлсэн хүний нэр (`String`), хоосон бол `null`. |
| `public int getWaitingCount()` | Одоо дараалалд хүлээж буй хүмүүсийн бодит тоог буцаана. | `int` (`count`) |

---

## 🧠 Ахисан түвшний анхаарах зүйлс (Edge Cases & Design)

1. **Индексийн хязгаар (`IndexOutOfBoundsException`):**
   * Зүүн тийш шилжүүлэх давталт `i = 0`-ээс `count - 2` хүртэл (`i < count - 1`) явах ёстой. Хэрэв `i < count` гэж бичвэл массив бүрэн дүүрсэн үед `queue[i + 1]` нь хязгаараас хальж алдаа гарна.
2. **Санах ой цэвэрлэх (`Memory Leak Prevention`):**
   * Элементүүдийг зүүн тийш шилжүүлсний дараа `queue[count - 1] = null;` гэж заавал цэвэрлэнэ. BlueJ дээр обьектыг **Inspect** хийж харахад хоосорсон нүднүүд `null` болж харагдах ёстой.
3. **Хугацааны үнэлгээ (Time Complexity):**
   * `join()` нь $O(1)$ хурдтай ажилладаг бол `serveNext()` нь массив шилжүүлдэг тул $O(n)$ хурдтай ажиллана.

---

## 💻 Кодын загвар (`WaitingLine.java`)

```java
public class WaitingLine {
    private String[] queue;
    private int count;

    public WaitingLine(int maxCapacity) {
        // TODO 1: maxCapacity урттай queue массивыг үүсгэж, count = 0 болгоно
    }

    public boolean join(String name) {
        // TODO 2: name != null ба count < queue.length бол нэмээд true буцаана
        return false;
    }

    public String serveNext() {
        // TODO 3: Хоосон бол null, үгүй бол queue[0]-ийг авч үлдсэнийг зүүн тийш шилжүүлнэ
        return null;
    }

    public int getWaitingCount() {
        return count;
    }
}
