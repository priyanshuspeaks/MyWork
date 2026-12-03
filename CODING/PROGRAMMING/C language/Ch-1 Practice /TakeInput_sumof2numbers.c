#include<stdio.h>
int main(){
    int x, y, z;

    // Prompt the user for inputs
    printf("Enter the first number: ");
    scanf("%d", &x);

    printf("Enter the second number: ");
    scanf("%d", &y);

    // Calculate the sum
    z = x + y;

    // Display the result
    printf("Sum of 2 numbers is : %d\n", z);
    return 0;
}