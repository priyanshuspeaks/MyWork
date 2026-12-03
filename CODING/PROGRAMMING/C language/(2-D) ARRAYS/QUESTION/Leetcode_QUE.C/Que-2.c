// WAP to Print transpose of a matrix without using any other matrix;

#include <stdio.h>

int main() {
    int r,c;
    printf("Enter number of rows in Array : ");
    scanf("%d",&r);
    printf("Enter number of columns in Array : ");
    scanf("%d",&c);
    int arr[r][c]; // inputed Array

    for (int i = 0; i < r; i++) {
        for (int j = 0; j < c; j++) {
            printf("arr[%d][%d] = ", i, j);
            scanf(" %d", &arr[i][j]); 
        }
    }

    // Display the 2D array to verify input
    printf("\nThe entered array is:\n"); 
    for (int i = 0; i < r; i++) {  
        for (int j = 0; j < c; j++) {
            printf("%d ", arr[i][j]); 
        }
        printf("\n");
    }

    // Display the Reverse Array
    printf("\nThe transpose of the array is:\n");
    for (int i = 0; i < c; i++) { // r <-> c . Bcz transpose matrix me rows and column reverse ho jayenge
        for (int j = 0; j < r; j++) {
            printf("%d ", arr[j][i]); // // i <-> j
        }
        printf("\n");
    }


    return 0;
}