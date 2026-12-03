#include <stdio.h>

int main() {
    int r,c;
    printf("Enter number of rows in Array : ");
    scanf("%d",&r);
    printf("Enter number of columns in Array : ");
    scanf("%d",&c);
    int ar[r][c]; // so total elements to be inputed is r * c

    for (int i = 0; i < r; i++) {
        for (int j = 0; j < c; j++) {
            printf("arr[%d][%d] = ", i, j);
            scanf(" %d", &ar[i][j]); // Leading space before %d handles stray characters
        }
    }

    // Display the 2D array to verify input
    printf("\nThe entered array is:\n");
    for (int i = 0; i < r; i++) {
        for (int j = 0; j < c; j++) {
            printf("%d ", ar[i][j]);
        }
        printf("\n");
    }

    return 0;
}