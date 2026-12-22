
#include <stdio.h>
#include "check.h"

/* isSorted : int[] int -> int   өсөх дараалалтай бол 1 */
int isSorted(int a[], int n)
{
    for (int i = 0; i < n - 1; i++)
    {
        if (a[i] > a[i + 1])
        {
            return 0;
        }
    }
    return 1;
}

// Bubble sort algorithm
/**
 * function bubbleSort(a, n)
    swaps ← 0
    for i from 0 to n − 2
        for j from 0 to n − 2 − i
            if a[j] > a[j + 1]
                t ← a[j]
                a[j] ← a[j + 1]
                a[j + 1] ← t
                swaps ← swaps + 1
            endif
        endfor
    endfor
    return swaps
endfunction
 */
int bubbleSort(int a[], int n)
{
    int swaps = 0;
    for (int i = 0; i < n - 1; i++)
    {
        for (int j = 0; j < n - 1 - i; j++)
        {
            if (a[j] > a[j + 1])
            {
                int t = a[j];
                a[j] = a[j + 1];
                a[j + 1] = t;
                swaps = swaps + 1;
            }
        }
    }
    return swaps;
}

/* selectionSort : int[] int -> int   жинхэнэ солилцооны тоо (min өөрөө байрандаа бол солихгүй) */
/**
 * function selectionSort(a, n)
    swaps ← 0
    for i from 0 to n − 1
        minIndex ← i
        for j from i + 1 to n
            if a[j] < a[minIndex]
                minIndex ← j
            endif
        endfor
        if minIndex ≠ i
            t ← a[i]
            a[i] ← a[minIndex]
            a[minIndex] ← t
            swaps ← swaps + 1
        endif
    endfor
    return swaps
endfunction
 */
int selectionSort(int a[], int n)
{
    int swaps = 0;
    for (int i = 0; i < n - 1; i++)
    {
        int minIndex = i;
        for (int j = i + 1; j < n; j++)
        {
            if (a[j] < a[minIndex])
            {
                minIndex = j;
            }
        }
        if (minIndex != i)
        {
            int t = a[i];
            a[i] = a[minIndex];
            a[minIndex] = t;
            swaps = swaps + 1;
        }
    }
    return swaps;
}

// 63 ******
// 70 *******
// 82 ********
// 88 ********
// 95 *********
void printBars(int a[], int n)
{
    for (int i = 0; i < n; i++)
    {
        printf("%3d ", a[i]);
        for (int k = 0; k < a[i] / 10; k++)
        {
            printf("*");
        }
        printf("\n");
    }
}

int main(void)
{
    printf("--- isSorted ---\n");
    int s[3] = {1, 2, 2};
    int u[3] = {3, 1, 2};
    checkInt(isSorted(s, 3), 1);
    checkInt(isSorted(u, 3), 0);

    printf("--- bubbleSort ---\n");
    int a[6] = {5, 2, 8, 1, 9, 3};
    checkInt(bubbleSort(a, 6), 7);
    checkInt(isSorted(a, 6), 1);
    checkInt(a[0], 1);
    checkInt(a[5], 9);

    printf("--- selectionSort ---\n");
    int b[6] = {5, 2, 8, 1, 9, 3};
    checkInt(selectionSort(b, 6), 3);
    checkInt(isSorted(b, 6), 1);
    int r[4] = {4, 3, 2, 1};
    checkInt(selectionSort(r, 4), 2);

    printf("--- 3B: scores ---\n");
    int scores[5] = {70, 82, 95, 63, 88};
    bubbleSort(scores, 5);
    printBars(scores, 5);

    return 0;
}
