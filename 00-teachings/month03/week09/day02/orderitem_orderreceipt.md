# Дасгал: `OrderItem` ба `OrderReceipt` — Объектын жагсаалт (`ArrayList`), `for-each` давталт болон `String.equals()`

## 🎯 Зорилго
Энэ дасгалаар та хоёр классын хоорондын хамаарал (**Object Composition**), `ArrayList<OrderItem>` дотор олон объект хадгалах, `for-each` давталтаар нийлбэр бодох, мөн текстийг `==` биш `.equals()` ашиглан харьцуулах чадварыг практик дээр эзэмшинэ.

---

## 📋 Шаардлага ба Үзүүлэлтүүд

### 1. Эхний класс: `OrderItem` (Захиалгын нэг бараа)
Энэ класс нь дэлгүүрийн нэг барааны мэдээллийг хадгална.

* **Талбарууд (`Fields`):**
  * `private String name;` — Барааны нэр
  * `private String category;` — Барааны ангилал (Жишээ нь: `"Жимс"`, `"Хүнс"`, `"Ундаа"`)
  * `private double price;` — Барааны үнэ
* **Байгуулагч (`Constructor`):**
  * `public OrderItem(String name, String category, double price)` — Гурван талбарт анхны утгуудыг онооно.
* **Методууд (`Methods`):**
  * `public String getCategory()` — Барааны ангиллыг буцаана.
  * `public double getPrice()` — Барааны үнийг буцаана.

---

### 2. Хоёр дахь класс: `OrderReceipt` (Худалдан авалтын баримт)
Энэ класс нь `OrderItem` объектуудыг `ArrayList`-д цуглуулж, ангилал тус бүрээр нийт дүнг тооцоолно.

* **Талбар (`Field`):**
  * `private ArrayList<OrderItem> items;` (`java.util.ArrayList`-ийг импортлоно)
* **Байгуулагч (`Constructor`):**
  * `public OrderReceipt()` — `items` жагсаалтыг хоосон `ArrayList` болгож эхлүүлнэ.
* **Методууд (`Methods`):**

| Метод | Тайлбар ба Логик | Буцах утга |
| :--- | :--- | :--- |
| `public void addItem(OrderItem item)` | Хэрэв `item != null` бол `items` жагсаалтад нэмнэ. | `void` |
| `public double getCategoryTotal(String targetCategory)` | 1. `double sum = 0.0;` хувьсагч үүсгэнэ.<br>2. `for (OrderItem item : items)` давталтаар бараа бүрийг шалгана.<br>3. Хэрэв `item.getCategory().equals(targetCategory)` үнэн бол `sum` дээр `item.getPrice()`-ийг нэмнэ.<br>4. Нийт дүнг буцаана. | `double` (`sum`) |

---

## ⚠️ Анхаарах зүйлс (Чухал дүрэм)

1. **`String` харьцуулалт (`.equals()` vs `==`):**
   * `item.getCategory() == targetCategory` гэж бичиж **болохгүй**. Учир нь `new String("Жимс")` гэх мэт шинээр үүссэн текстийг `==` нь `false` гэж үздэг. Текстийн утгыг үргэлж `.equals()`-ээр шалгана.
2. **`null` хамгаалалт:**
   * `addItem(null)` дуудсан үед жагсаалт руу `null` оруулахгүй байх нөхцөлийг заавал шалгана. Эс бөгөөс `for-each` давталт дотор `item.getCategory()` дуудахад `NullPointerException` гарна.

---


```
