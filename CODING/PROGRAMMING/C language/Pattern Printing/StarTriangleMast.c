// write a program to print the following pattern
// take n as input from the user according to which the pattern will be printed
//    *
//   **
//  ***
// ****

#include <stdio.h>

void printPattern(int n) {
    for (int i = 1; i <= n; i++) { // Loop for the number of rows
        for (int j = 1; j <= i; j++) { // Loop for the elements in a row
            // Print 1 for odd index, 0 for even index
            if ((i + j) % 2 == 0)
                printf("1");
            else
                printf("0");
        }
        printf("\n"); // Move to the next row
    }
}

int main() {
    int n;
    printf("Enter the value of n: ");
    scanf("%d", &n);
    for(int i=1; i<=n; i++){
        for(int j=1; j<=n; j++){
            if(j<=n-i)
                printf(" ");
            else
                printf("*");
        }
        printf("\n");
    }
    return 0;
}