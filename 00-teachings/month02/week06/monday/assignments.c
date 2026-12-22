#include <stdio.h>

struct student
{
    char name[20];
    int quiz;
    int project;
};

struct student group[4] =
    {{"Aki", 80, 90}, {"Sora", 60, 60}, {"Mina", 95, 91}, {"Ren", 45, 55}};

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

double final_score(struct student s)
{
    return 0.4 * s.quiz + 0.6 * s.project;
}
char letter_grade(double n)
{
    if (n >= 90)
    {
        return 'A';
    }
    else if (n >= 80)
    {
        return 'B';
    }
    else if (n >= 70)
    {
        return 'C';
    }
    else if (n >= 60)
    {
        return 'D';
    }
    else
    {
        return 'F';
    }
}
/* count_grade : struct student[] int char -> int
   өгөгдсөн үсгэн үнэлгээтэй сурагчийн тоо (final_score, letter_grade) */
int count_grade(struct student students[], int size, char grade)
{
    int c = 0;
    for (int i = 0; i < size; i++)
    {
        if (letter_grade(final_score(students[i])) == grade)
        {
            c = c + 1;
        }
    }
    return c;
}

/* second_max : int[] int -> int   n >= 2 */
/**
 * function second_max(a, n)
    if a[1] > a[0]
        max1 ← a[1];  max2 ← a[0]
    else
        max1 ← a[0];  max2 ← a[1]
    endif
    for i from 2 to n − 1
        if a[i] > max1
            max2 ← max1
            max1 ← a[i]
        elseif a[i] > max2
            max2 ← a[i]
        endif
    endfor
    return max2
endfunction
 */
int second_max(int scores[], int size)
{
    int max1 = scores[0];
    int max2 = scores[1];

    if (scores[1] > scores[0])
    {
        max1 = scores[1];
        max2 = scores[0];
    }

    for (int i = 2; i < size; i++)
    {
        if (scores[i] > max1)
        {
            max2 = max1;
            max1 = scores[i];
        }
        else if (scores[i] > max2)
        {
            max2 = scores[i];
        }
    }
    return max2;
}

/* count_in_range : int[] int int int -> int   lo <= a[i] <= hi */
int count_in_range(int a[], int n, int lo, int hi)
{
    int c = 0;
    for (int i = 0; i < n; i++)
    {
        if (lo <= a[i] && a[i] <= hi)
        {
            c = c + 1;
        }
    }
    return c;
}

int main(void)
{
    int scores[5] = {70, 82, 95, 63, 88};
    int b[6] = {5, 2, 7, 2, 9, 1};
    check_int(second_max(scores, 5), 88);
    check_int(second_max(b, 6), 7);
    check_int(count_grade(group, 4, 'A'), 1);
    check_int(count_grade(group, 4, 'F'), 1);
    check_int(count_grade(group, 4, 'C'), 0);
    check_int(count_in_range(scores, 5, 80, 90), 2);
    check_int(count_in_range(scores, 5, 0, 100), 5);
    return 0;
}
