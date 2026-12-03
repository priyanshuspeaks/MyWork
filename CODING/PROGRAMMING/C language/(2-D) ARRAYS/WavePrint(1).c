// 1 2 3
// 4 5 6
// 7 8 9

// print wave pattern (zig-zag) : 
// 1 2 3 
// 6 5 4 
// 7 8 9

#include <stdio.h>

int main() {
    int r, c;
    printf("Enter number of rows in matrix: ");
    scanf("%d", &r);
    printf("Enter number of columns in matrix: ");
    scanf("%d", &c);
    int arr[r][c]; // Inputted Array

    // Input elements of the matrix
    for (int i = 0; i < r; i++) {
        for (int j = 0; j < c; j++) {
            printf("arr[%d][%d] = ", i, j);
            scanf("%d", &arr[i][j]); 
        }
    }

    // Print the matrix in a zig-zag manner
    for (int i = 0; i < r; i++) {
        if (i % 2 == 0) {
            // For even rows, print left to right
            for (int j = 0; j < c; j++) {
                printf("%d ", arr[i][j]);
            }
        } 
        else {
            // For odd rows, print right to left
            for (int j = c - 1; j >= 0; j--) {
                printf("%d ", arr[i][j]);
            }
        }
        printf("\n");
    }

    return 0;
}