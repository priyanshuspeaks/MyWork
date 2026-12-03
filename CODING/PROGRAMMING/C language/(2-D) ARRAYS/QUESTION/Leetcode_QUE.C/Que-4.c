// WAP to print the rotated matrix which is rotated by 90 degree clockwise.
// should valid For any matrix : sq or rec 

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
// Matrix transpose :
    int transpose[c][r]; //  r <-> c  To store transpose of an array. Bcz transpose matrix me rows and column reverse ho jayenge

    for(int i=0; i<c; i++){
        for(int j=0; j<r; j++){
            transpose[i][j]=arr[j][i]; // imp. step
        }
    }
    // for(int i=0; i<r; i++){
    //     for(int j=0; j<c; j++){
    //         transpose[j][i]=arr[i][j]; // imp. step
    //     }
    // }
    
    // Display the transpose matrix
    printf("\nThe transpose matrix is:\n");
    for (int i = 0; i < c; i++) {
        for (int j = 0; j < r; j++) {
            printf("%d ", transpose[i][j]);
        }
        printf("\n");
    }

// Rotated matrix by 90 CW :
    for(int i=0; i<c; i++){
        for(int j=0; j<r/2; j++){
            int temp = transpose[i][j];
            transpose[i][j] = transpose[i][r-1-j];
            transpose[i][r-1-j] = temp;
        }
    }

    // Display the Rotated Array
    printf("\nThe transpose of the array is:\n");
    for (int i = 0; i < c; i++) { // r <-> c . Bcz transpose matrix me rows and column reverse ho jayenge
        for (int j = 0; j < r; j++) {
            printf("%d ", transpose[i][j]);
        }
        printf("\n");
    }
    
    return 0;
}