#include<stdio.h>

int main() {
    long int base, power, result = 1;
    printf("Enter the base: ");
    scanf("%ld", &base);
    printf("Enter the power: ");
    scanf("%ld", &power);

    // Handle edge cases
    if (power == 0) {
        printf("\nThe value of %ld raised to the power %ld is 1.", base, power);
    } 
    else if (power < 0) {
        printf("\nNegative powers are not supported in this program.");
    } 
    else {
        // Calculate power for positive values
        for (int i = 1; i <= power; i++) {
            result = result * base;
        }
        printf("\nThe value of %ld raised to the power %ld is %ld.", base, power, result);
    }

    return 0;
}