#include <stdio.h>
#include <string.h>
#include "check.h"

void ex01()
{
    int x = 5;
    int *p = &x;
    *p = 10;
    printf("%d\n", x);
    printf("%d\n", &x);
    printf("%d\n", &p);
}

/* count_spaces : char[] -> int */
int countSpaces(char characters[])
{
    int counter = 0;
    int charLength = strlen(characters);
    for (int i = 0; i < charLength; i++)
    {
        if (characters[i] == ' ')
        {
            counter = counter + 1;
        }
    }
    return counter;
}
/* clamp : int* int int -> void   *x-ийг lo..hi мужид оруулна */
void clamp(int *x, int lo, int hi)
{
    if (*x <= lo)
    {
        *x = lo;
    }
    if (*x >= hi)
    {
        *x = hi;
    }
}
/* order : int* int* -> void   *a <= *b болгоно (шаардлагатай бол солино) */

void order(int *a, int *b)
{
    if (*a > *b)
    {
        int t = *a;
        *a = *b;
        *b = t;
    }
}
int main(void)
{
    ex01();
    checkInt(countSpaces("GET / HTTP/1.1"), 2);
    checkInt(countSpaces("abc"), 0);
    checkInt(countSpaces("a b c d"), 3);

    // clamp
    int v = 120;
    clamp(&v, 0, 100);
    checkInt(v, 100);
    int w = -5;
    clamp(&w, 0, 100);
    checkInt(w, 0);
    int z = 50;
    clamp(&z, 0, 100);
    checkInt(z, 50);

    // order
    int a = 3, b = 5;
    order(&a, &b);
    checkInt(a, 3);
    checkInt(b, 5);
}
