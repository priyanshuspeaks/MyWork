// 1 2 3
// 4 5 6
// 7 8 9

// print wave pattern (zig-zag) : 
// 7 4 1
// 2 5 8
// 9 6 3

// or say: 7 4 1 2 5 8 9 6 3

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
    for (int j = 0; j < r; j++) {
        if (j % 2 == 0) {
            // For even rows, print bottom to top
            for (int i = r - 1; i >= 0; i--) {
                printf("%d ", arr[i][j]);
            }
        } 
        else {
            // For odd columns, top to bottom
            for (int i = 0; i < r; i++) {
                printf("%d ", arr[i][j]);
            }
        }
        printf("\n");
    }

    return 0;
}
 