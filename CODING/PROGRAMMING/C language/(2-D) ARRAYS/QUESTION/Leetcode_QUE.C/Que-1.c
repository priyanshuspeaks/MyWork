// WAP to Print transpose of a matrix by storing it into another matix

#include <stdio.h>

int main() {
    int r,c;
    printf("Enter number of rows in matrix : ");
    scanf("%d",&r);
    printf("Enter number of columns in matrix : ");
    scanf("%d",&c);
    int arr[r][c]; // inputed Array

    for (int i = 0; i < r; i++) {
        for (int j = 0; j < c; j++) {
            printf("arr[%d][%d] = ", i, j);
            scanf(" %d", &arr[i][j]); 
        }
    }
    int transpose[c][r]; //  r <-> c  To store transpose of an array. Bcz transpose matrix me rows and column reverse ho jayenge
    for(int i=0; i<r; i++){
        for(int j=0; j<c; j++){
            transpose[j][i]=arr[i][j]; // imp. step
        }
    }

    // for(int i=0; i<c; i++){
    //     for(int j=0; j<r; j++){
    //         transpose[i][j]=arr[j][i]; // imp. step
    //     }
    // }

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
            printf("%d ", transpose[i][j]);
        }
        printf("\n");
    }


    return 0;
}