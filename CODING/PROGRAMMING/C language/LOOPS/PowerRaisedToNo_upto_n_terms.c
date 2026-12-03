#include<stdio.h>

int main() {
    long int base, power, result = 1;
    printf("Enter the base: ");
    scanf("%ld", &base);
    printf("Enter the power: ");
    scanf("%ld", &power);
    printf("The seies will be :\n");
    if (power == 0) {
        printf("1");
    } 
    else {
        // Calculate power for positive values
        for (int i = 1; i <= power; i++) {
            result = result * base;
            printf("%ld ",result);
        }  
    }
    return 0;
}