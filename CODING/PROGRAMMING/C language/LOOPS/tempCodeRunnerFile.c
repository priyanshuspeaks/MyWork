#include <stdio.h>

int main() {
    int n;
    printf("Enter the number: ");
    scanf("%d", &n);

    int product = 1;

    if (n >= 1) {
        printf("\nFactorials of the first %d natural numbers are:", n);
        for (int i = 1; i <= n; i++) {
            product = product * i; // Multiply to compute factorial
            printf("\n%d! = %d", i, product);
        }
    } else {
        printf("\nFactorial of 0 is 1.");
    }

    return 0;
}