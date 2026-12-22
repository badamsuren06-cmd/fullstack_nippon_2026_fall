#include <stdio.h>
#include <stdbool.h>
/**
 * Ex01 1: Нийт үнийн дүн ба хөнгөлөлт (Үржих * оператор)

 * Ойлголт: Бутархай тоог хувиар бодох (double үржүүлэх).
 * Даалгавар: Барааны үндсэн үнэ (double price) болон хөнгөлөлтийн хувийг
 * (double discount_percent, жишээ нь 0.20 гэдэг нь 20%) авч,
 * хөнгөлөгдсөн үнийг бодож буцаадаг
 * double apply_discount(double price, double discount_percent) функц бич.

 * Турших утга: apply_discount(100.0, 0.15) -> Гаралт: 85.00.
 */
double apply_discount(double price, double discount_percent)
{
    return price * (1.0 - discount_percent);
}
/**
 * Ex 2: Нийт минутаас цагийг олох (Бүхэл тооны хуваалт /)
 * Ойлголт: C хэлд int-ийг int-д хуваахад орноос хойшхи бутархай орхигдож, зөвхөн бүхэл хэсэг нь үлддэг.
 *  Даалгавар: Нийт минутыг авч, хэдэн бүтэн цаг болж байгааг
 * буцаадаг int get_hours(int total_minutes) функц бич.

 * Турших утга: get_hours(135) ->
 * Гаралт: 2 (Учир нь 135 мин = 2 цаг 15 мин).
 */
int get_hours(int total_minutes)
{
    return total_minutes / 60;
}

/**
 * Ex03: Жижиг үсгийг том үсэг болгох (char арифметик)
 * Ойлголт: ASCII хүснэгтэд жижиг үсэг болон том үсгийн хооронд тогтмол зайн зөрүү (32) байдаг.
 * Даалгавар: Англи цагаан толгойн жижиг үсэг авч, түүнийг том үсэг болгон буцаадаг char to_upper_case(char c) функц бич.

 * Турших утга: to_upper_case('g') -> Гаралт: 'G'.
 * Hint: Жижиг үсгээс 'a' - 'A' буюу 32-ыг хасахад том үсэг болно.
 */
char to_upper_case(char c)
{
    return c - 32;
}

/**
 * bool төрөл дээрх жишээнүүд (<stdbool.h>)
* Exercise 04: Сөрөг тоо мөн эсэхийг шалгах
* Ойлголт: Харьцуулах оператор ашиглан буль утга буцаах.

* Даалгавар: Өгөгдсөн тоо сөрөг эсэхийг шалгадаг
* bool is_negative(int number) функц бич.
* return x > 0
* Турших утга: is_negative(-5) -> true, is_negative(10) -> false.
 */
bool is_negative(int number)
{
    return number < 0;
}

/**
 * Exercise 05: Тэгш ба Эерэг тоо мөн үү? (Логик AND &&)
 * a % 2 == 0 && a > 0
 * Ойлголт: Хоёр нөхцөлийг нэгэн дөрөвт шалгах.
 * Даалгавар: Тоо эерэг (0-ээс их) БА тэгш эсэхийг шалгадаг
 * bool is_positive_and_even(int number) функц бич.

 * Турших утга:
 is_positive_and_even(4) -> true,
 is_positive_and_even(-4) -> false.
 */

/** Exercise 06
 * Сүүлийн орны цифрийг утга солихгүйгээр 0 болгох
 * Даалгавар: Өгөгдсөн эерэг бүхэл тооны хамгийн сүүлийн орны цифрийг хасаж, 0 болгодог int round_down_to_ten(int n) функц бич.
 * Жишээ нь: 47 гэж орж ирвэл 40, 129 гэж орж ирвэл 120 болгоно.
 * Хязгаарлалт: Зөвхөн бүхэл тооны хуваалт (/), үржүүлэх (*) эсвэл модуло (%) арифметик оператор ашиглана.
 */
int round_down_to_ten(int n)
{
    // Арифметик оператор ашиглан сүүлийн оронг 0 болгоно
    return (n / 10) * 10;
    // Эсвэл: return n - (n % 10);
}
/** Exercise 07
 * Тооны Дор хаяж 2 нь Эерэг эсэхийг шалгах (Логик Алгебр
 * Даалгавар: 3 бүхэл тоо (a, b, c) авна. Тэдгээрийн дор хаяж 2 нь эерэг (> 0) бол true, үгүй бол false буцаадаг
 * bool at_least_two_positive(int a, int b, int c) функц бич.
 * Хязгаарлалт: if эсвэл ямар ч давталт ашиглаж болохгүй.
 * Зөвхөн харьцуулах (>), логик (&&, ||), арифметик операторуудыг хавсаргана.
 * Логик заавар:
 * (a > 0 AND b > 0) OR (b > 0 AND c > 0) OR (a > 0 AND c > 0)
 *
 */
bool at_least_two_positive(int a, int b, int c)
{
    // Арифметик нэмэгдэл болон харьцуулах операторын комбинаци
    return ((a > 0) + (b > 0) + (c > 0)) >= 2;
}
/* check_int : бүхэл тоо тэнцүү бол PASS (C-ийн check-expect) */
void check_int(int actual, int expected)
{
    if (actual == expected)
    {
        printf("PASS\n");
    }
    else
    {
        printf("FAIL: %d гарсан, %d хүлээсэн\n", actual, expected);
    }
}

/* check_double : зөрүү 0.001-ээс бага бол PASS (L8: double яг биш) */
void check_double(double actual, double expected)
{
    double diff = actual - expected;
    if (diff < 0.001 && diff > -0.001)
    {
        printf("PASS\n");
    }
    else
    {
        printf("FAIL: %f гарсан, %f хүлээсэн\n", actual, expected);
    }
}

int main(void)
{
    check_double(apply_discount(100.0, 0.15), 85.0);
    check_int(get_hours(135), 2);
    printf("Capital Letter = %c\n", to_upper_case('a')); // 'A'
    check_int(round_down_to_ten(47), 40);
    return 0;
}
