#include <stdio.h>
#include <stdbool.h>

// ===== Энгийн =====

void printGreeting(int times)
{
    // TODO: 1-ээс times хүртэл давтаж "%d. Сайн уу!\n" хэвлэ
    for (int i = 0; i < times; i++)
    {
        printf("Сайн уу!\n");
    }
}
// Дасгал 1: printGreeting(3)
// 1. Сайн уу!
// 2. Сайн уу!
// 3. Сайн уу!

void printEvenNumbers(int limit)
{
    // TODO: i = 2-оос эхэлж, i += 2 алхамтай давт
    for (int i = 2; i <= limit; i += 2)
    {
        printf("%d ", i);
    }
}
// Дасгал 2: printEvenNumbers(10)
// 2 4 6 8 10

void printLetters(char from, char to)
{
    // TODO: char c = from; c <= to; c++
    for (char c = from; c <= to; c++)
    {
        printf("%c ", c);
    }
    printf("\n");
}
// Дасгал 3: printLetters('a', 'f')
// a b c d e f
//
// printLetters('z', 'z')
// z

void printStarLine(int n)
{
    // TODO: n удаа '*' хэвлээд, давталтын дараа "\n"
}
// Дасгал 4: printStarLine(5)
// *****

void countdownBy(int from, int step)
{
    // TODO: i = from; i > 0; i -= step
}
// Дасгал 5: countdownBy(20, 5)
// 20 15 10 5
//
// countdownBy(10, 3)
// 10 7 4 1
//
// countdownBy(10, 10)
// 10

// ===== Дунд =====

void printTriangle(int height)
{
    // TODO: row = 1-ээс height хүртэл: printStarLine(row)
}
// Дасгал 6: printTriangle(4)
// *
// **
// ***
// ****
//
// printTriangle(1)
// *

void printFizzBuzz(int n)
{
    // TODO: 1-ээс n хүртэл давт
    // TODO: Эхлээд 15-д хуваагдах эсэхийг шалга, дараа нь 3, дараа нь 5, бусад нь тоо
}
// Дасгал 7: printFizzBuzz(15)
// 1
// 2
// Fizz
// 4
// Buzz
// Fizz
// 7
// 8
// Fizz
// Buzz
// 11
// Fizz
// 13
// 14
// FizzBuzz

void printClockHours(int startHour, int count)
{
    // TODO: i = 0-ээс count хүртэл давт
    // TODO: (startHour + i) % 24 утгыг хэвлэ
}
// Дасгал 8: printClockHours(22, 5)
// 22 23 0 1 2
//
// printClockHours(23, 2)
// 23 0

// ===== Хэцүү =====

void printSpaces(int n)
{
    // TODO: n удаа ' ' хэвлэ (\n хэвлэхгүй!)
}

void printPyramid(int height)
{
    // TODO: row = 1-ээс height хүртэл:
    //         printSpaces(height - row);
    //         од хэвлэх — хэдэн ширхэг? (printStarLine ашиглаж болох уу? Яагаад?)
}
// Дасгал 9: printPyramid(4)
//    *
//   ***
//  *****
// *******

void printMonthCalendar(int firstWeekday, int daysInMonth)
{
    printf("Ня Да Мя Лх Пү Ба Бя\n");
    // TODO: firstWeekday удаа "   " (3 зай) хэвлэ
    // TODO: day = 1-ээс daysInMonth хүртэл:
    //         printf("%3d", day);
    //         (firstWeekday + day) % 7 == 0 бол "\n"
    // TODO: Давталтын дараа сүүлийн мөр \n-ээр төгссөн эсэхийг шалгаад, үгүй бол "\n"
}
// Дасгал 10: printMonthCalendar(6, 30)      (1-ний өдөр Бямба)
// Ня Да Мя Лх Пү Ба Бя
//                     1
//   2  3  4  5  6  7  8
//   9 10 11 12 13 14 15
//  16 17 18 19 20 21 22
//  23 24 25 26 27 28 29
//  30
//
// printMonthCalendar(0, 28)                  (1-ний өдөр Ням)
// Ня Да Мя Лх Пү Ба Бя
//   1  2  3  4  5  6  7
//   8  9 10 11 12 13 14
//  15 16 17 18 19 20 21
//  22 23 24 25 26 27 28
//
// printMonthCalendar(5, 31)                  (1-ний өдөр Баасан)
// Ня Да Мя Лх Пү Ба Бя
//                  1  2
//   3  4  5  6  7  8  9
//  10 11 12 13 14 15 16
//  17 18 19 20 21 22 23
//  24 25 26 27 28 29 30
//  31

int main(void)
{
    // TODO: Функц бүрийг дээрх жишээний утгуудаар дуудаж, гаралт нь
    //       хүлээгдэж буй үр дүнтэй яг таарч байгаа эсэхийг шалга.
    printGreeting(3);
    printLetters('a', 'f');
    return 0;
}
