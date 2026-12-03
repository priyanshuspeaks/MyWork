#include<stdio.h>

int main() {
    int n;
    int a = 1, b = 1, sum = 0; // Initialize variables
    printf("Enter a positive number: ");
    scanf("%d", &n);

    if (n <= 0) {
        printf("\nInvalid input! Please enter a positive number.");
    } 
    else if (n == 1 || n == 2) {
        printf("\nThe %dth Fibonacci number is %d.", n, a);
    } 
    else {
        for (int i = 1; i <= (n - 2); i++) {
            sum = a + b;
            a = b;
            b = sum;
        }
        printf("\nThe %dth Fibonacci number is %d.", n, sum);
    }

    return 0;
}