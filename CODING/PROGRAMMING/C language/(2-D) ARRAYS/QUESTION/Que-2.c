// Write a program to store 10 at every index of a 2-D matrix with five rows and five columns
#include <stdio.h>

int main() {
    int r =5, c=5;
    
    int ar[r][c]; // c=4 bcoz in each row roll no , P marks, C marks, M marks

    for (int i = 0; i < r; i++) {
        for (int j = 0; j < c; j++) {
            ar[i][j] = 10;
        }
    }

    printf("\nThe obtained matrix is:\n");
    for (int i = 0; i < r; i++) {
        for (int j = 0; j < c; j++) {
            printf("%d ", ar[i][j]);
        }
        printf("\n");
    }

    return 0;
}