// Leetcode Que no-54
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

    // Initialize boundaries
    int minr = 0, maxr = r - 1;   // Row boundaries
    int minc = 0, maxc = c - 1;   // Column boundaries
    int tne = r * c;              // Total number of elements
    int count = 0;

    // Spiral traversal
    while (count < tne) {
        // Print the minimum row (left to right)
        for (int j = minc; j <= maxc && count < tne; j++) {
            printf("%d ", arr[minr][j]);
            count++;
        }
        minr++;

        // Print the maximum column (top to bottom)
        for (int i = minr; i <= maxr && count < tne; i++) {
            printf("%d ", arr[i][maxc]);
            count++;
        }
        maxc--;

        // Print the maximum row (right to left)
        for (int j = maxc; j >= minc && count < tne; j--) {
            printf("%d ", arr[maxr][j]);
            count++;
        }
        maxr--;

        // Print the minimum column (bottom to top)
        for (int i = maxr; i >= minr && count < tne; i--) {
            printf("%d ", arr[i][minc]);
            count++;
        }
        minc++;
    }

    return 0;
}