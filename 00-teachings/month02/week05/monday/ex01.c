#include <stdio.h>
// IF ELSE
// (cond )

// racket дээр age гэдэг парамертраас хамаараад
// 0 < age <= 12 baby
// 13 < age <= 19 teenager
// 20 < age <= 65 adult
// 65 < age senior
// if ( 0 < age && age <= 12)
// else if ( 13 < age && age <= 19)
// else if (20 < age && age <= 65)
// else if (65 < age)
// else {
// }
// get_age_category => snake case

void getAgeCategory(int age)
{
    if (0 < age && age <= 12)
    {
        printf("baby\n");
    }
    else if (13 < age && age <= 19)
    {
        printf("teenager\n");
    }
    else if (20 < age && age <= 65)
    {
        printf("adult\n");
    }
    else if (65 < age && age <= 120)
    {
        printf("senior\n");
    }
    else
    {
        printf("invalid age\n");
    }
}

int main(void)
{
    // side effect
    getAgeCategory(5);    // Гаралт: baby
    getAgeCategory(15);   // Гаралт: teenager
    getAgeCategory(30);   // Гаралт: adult
    getAgeCategory(70);   // Гаралт: senior
    getAgeCategory(-1);   // Гаралт: invalid age
    getAgeCategory(1000); // Гаралт: invalid age
    return 0;
}
