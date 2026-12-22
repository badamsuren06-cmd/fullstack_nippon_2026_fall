#include <stdio.h>
#include <stdbool.h>
// Дасгал 1: checkIsDigitChar(char c)
// Зорилго: Тэмдэгт c нь '0'-ээс '9' хүртэлх тоон цифр мөн эсэхийг шалгах.
bool checkIsDigitChar(char c)
{
    if (c >= '0' && c <= '9')
    {
        return true;
    }
    else
    {
        return false;
    }
}

// Шаардлага: Харьцуулах (>=, <=) ба логик AND (&&) оператор ашиглан bool утга буцаана.

//// Дасгал 2: getTemperatureStatus(double temp)
// Зорилго: Цаг агаарын хэмийг авч, түүнд тохирох төлвийг буцаах (Racket-ийн cond-той ижил).
// Нөхцөл:temp < 0.0 -> 'C' (Cold / Хүйтэн)
// 0.0 <= temp <= 30.0 -> 'N' (Normal / Хэвийн)
// temp > 30.0 -> 'H' (Hot / Халуун)
// Буцах төрөл: char
char getTemperatureStatus(double temp)
{
    if (temp < 0.0)
    {
        return 'C';
    }
    else if (temp <= 30.0)
    {
        return 'N';
    }
    else
    {
        return 'H';
    }
}
///// Дасгал 3: getGrade(int score)
// Зорилго: 0-100 хүртэлх оноог авч, түүнд тохирох үсгэн дүнг буцаах.
// Нөхцөл: score >= 90 -> 'A'
//         80 <= score < 90 -> 'B'
//         70 <= score < 80 -> 'C'
//         60 <= score < 70 -> 'D'
//         score < 60 -> 'F'
// Буцах төрөл: char
// Шаардлага: if / else if / else хэлхээ ашиглана. Нөхцөлийн дарааллыг
// зөв сонговол нэг нөхцөлд зөвхөн нэг харьцуулалт хангалттай
char getGrade(int score)
{
    if (score >= 90)
    {
        return 'A';
    }
    else if (score >= 80)
    {
        return 'B';
    }
    else if (score >= 70)
    {
        return 'C';
    }
    else if (score >= 60)
    {
        return 'D';
    }
    else
    {
        return 'F';
    }
}
//// Дасгал 4: isLeapYear(int year)
// Зорилго: Өгөгдсөн он өндөр жил мөн эсэхийг шалгах.

// Дүрэм: 4-т хуваагддаг бол өндөр жил,
//        гэхдээ 100-д хуваагддаг бол өндөр жил БИШ,
//        гэхдээ 400-д хуваагддаг бол өндөр жил.
// Буцах төрөл: bool
// Шаардлага: % (үлдэгдэл), && , || операторуудыг ашиглана.
// Шалгах утгууд: 2024 -> true, 1900 -> false, 2000 -> true, 2023 -> false
bool isLeapYear(int year)
{
    if (year % 400 == 0)
    {
        return true;
    }
    else if (year % 100 == 0)
    {
        return false;
    }
    else if (year % 4 == 0)
    {
        return true;
    }
    else
    {
        return false;
    }
}
//// Дасгал 5: calculateTicketPrice(int age, bool isWeekend)
// Зорилго: Насны бүлэг ба амралтын өдөр эсэхээс хамаарч тасалбарын үнийг тооцох.

// Үндсэн үнэ:  age < 6   -> 0
//              6 <= age <= 17 -> 5000
//              18 <= age <= 64 -> 10000
//              age >= 65 -> 6000
// Амралтын өдөр (isWeekend == true) бол үндсэн үнэ дээр 2000 нэмнэ,
// харин 0 төгрөгийн тасалбар (age < 6) хэвээр 0 байна.
// Буцах төрөл: int
// Шаардлага: Эхлээд үндсэн үнийг хувьсагчид хадгалж, дараа нь
// амралтын өдрийн нэмэгдлийг тусад нь if-ээр нэмнэ. Хоёр if-ийг нэг
// том хэлхээнд нийлүүлэхгүй.
int calculateTicketPrice(int age, bool isWeekend)
{
    int price = 0;
    if (age < 6)
    {
        price = 0;
    }
    else if (age <= 17)
    {
        price = 5000;
    }
    else if (age <= 64)
    {
        price = 10000;
    }
    else
    {
        price = 6000;
    }

    if (isWeekend && price > 0)
    {
        price = price + 2000;
    }

    return price;
}

// Дасгал 6
void printCountdown(int n)
{
    // TODO: i-г n-ээс эхлүүлж, i >= 1 байх хооронд i-- хийж давт
    // TODO: Давталт бүрт i-г зайтай хэвлэ
    // TODO: Давталт дууссаны дараа "Start!\n" хэвлэ
    for (int i = n; i >= 1; i = i - 1)
    {
        printf("%d ", i);
    }
    printf("Start!\n");
}
// Дасгал 7
int sumOfRange(int from, int to)
{
    int sum = 0;
    // TODO: i-г from-оос to хүртэл давтаж sum дээр нэм
    for (int i = from; i < to; i++)
    {
        sum = sum + i;
    }
    return sum;
}

int main(void)
{
    printCountdown(10);
    printf("%d ", sumOfRange(10, 15));
    // 10 + 11 + 12 + 13 + 14 + 15
    //
    return 0;
}
