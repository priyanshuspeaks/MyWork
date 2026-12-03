#include<stdio.h>

int main() {
    int r, c;

    // Input number of rows and columns
    printf("Enter number of rows of matrix: ");
    scanf("%d", &r);
    printf("Enter number of columns of matrix: ");
    scanf("%d", &c);

    if (r <= 0 || c <= 0) {
        printf("Rows and columns must be positive integers.\n");
        return 1;
    }

    int arr[r][c], Arr[r][c];

    // Input elements of the first matrix
    printf("Enter elements of the first matrix:\n");
    for (int i = 0; i < r; i++) {
        for (int j = 0; j < c; j++) {
            scanf("%d", &arr[i][j]);
        }
    }

    // Input elements of the second matrix and add directly adding it to the first matrix
    printf("Enter elements of the second matrix:\n");
    for (int i = 0; i < r; i++) {
        for (int j = 0; j < c; j++) {
            scanf("%d", &Arr[i][j]);
            arr[i][j] += Arr[i][j]; // Add the second matrix's value to the first
        }
    }

    // Display the resulting sum matrix
    printf("Addition of the two matrices:\n");
    for (int i = 0; i < r; i++) {
        for (int j = 0; j < c; j++) {
            printf("%4d ", arr[i][j]); // Align numbers with 4 spaces
        }
        printf("\n");
    }

    return 0;
}


/* input arr[i] 
input Arr[i]
arr[i] += Arr[i];
printf("%d",arr[i]);
*/