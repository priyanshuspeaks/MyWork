// Write a program to store roll number and marks of P,C,M obtained by  r number of students side-by-side in a matrix
#include <stdio.h>

int main() {
    int r;
    printf("Enter number of students : ");
    scanf("%d",&r);

    int ar[r][4]; // c=4 bcoz in each row roll no , P marks, C marks, M marks

    for (int i = 0; i < r; i++) {
        printf("Enter Roll No, P,C,M marks :\n ");
        for (int j = 0; j < 4; j++) {
            scanf(" %d", &ar[i][j]);
        }
    }

    printf("\nThe marks o P,C,M of following students acc to Roll No is:\n");
    for (int i = 0; i < r; i++) {
        for (int j = 0; j < 4; j++) {
            printf("%d ", ar[i][j]);
        }
        printf("\n");
    }

    return 0;
}