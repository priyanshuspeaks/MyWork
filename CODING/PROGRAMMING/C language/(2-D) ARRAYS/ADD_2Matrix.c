// To matrix can only be added if they have same number of rows and columns

//The product of two matrices is only defined if the number of columns in the first matrix is equal to the number of rows in the second matrix.

#include<stdio.h>
int main() {
    int r, c;

    // Input number of rows and columns
    printf("Enter number of rows of matrix: ");
    scanf("%d", &r);
    printf("Enter number of columns of matrix: ");
    scanf("%d", &c);

    // if (r <= 0 || c <= 0){
    //     printf("Rows and columns must be positive integers.\n");
    //     return 1;
    // }

    int matrix1[r][c], matrix2[r][c], sum[r][c];

    // Input elements of the first matrix
    printf("Enter elements of the first matrix:\n");
    for (int i = 0; i < r; i++) {
        for (int j = 0; j < c; j++) {
            scanf("%d", &matrix1[i][j]);
        }
    }

    // Input elements of the second matrix
    printf("Enter elements of the second matrix:\n");
    for (int i = 0; i < r; i++) {
        for (int j = 0; j < c; j++) {
            scanf("%d", &matrix2[i][j]);
        }
    }

    // Add the two matrices
    for (int i = 0; i < r; i++) {
        for (int j = 0; j < c; j++) {
            sum[i][j] = matrix1[i][j] + matrix2[i][j];
        }
    }

    // Display the sum matrix
    printf("Addition of the two matrices:\n");
    for (int i = 0; i < r; i++) {
        for (int j = 0; j < c; j++) {
            printf("%d ", sum[i][j]); // Align numbers with 4 spaces
        }
        printf("\n");
    }

    return 0;
}