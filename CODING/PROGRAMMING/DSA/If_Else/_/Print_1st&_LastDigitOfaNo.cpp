#include <stdio.h>

int main() {
    int num, firstDigit, lastDigit;

    printf("Enter a number: ");
    scanf("%d", &num);

    // Find last digit
    lastDigit = num % 10;

    // Find first digit
    int temp = num;
    while (temp >= 10) {
        temp = temp / 10;
    }
    firstDigit = temp;

    printf("First digit: %d\n", firstDigit);
    printf("Last digit: %d\n", lastDigit);

    return 0;
}