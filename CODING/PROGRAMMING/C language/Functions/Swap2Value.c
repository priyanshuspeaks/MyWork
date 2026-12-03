#include<stdio.h>

int main(){
    int a,b;
    printf("Enter the value of a : ");
    scanf("%d",&a);
    printf("Enter the value of b : ");
    scanf("%d",&b);
    printf("Before swapping a = %d and b = %d\n",a,b);
    
    // Method #1 : Using 3rd variable
    int temp = a;
    a = b;
    b = temp;

    // Method #2 : Without using 3rd variable
    a = a + b;
    b = a - b;
    a = a - b;

    printf("After swapping a = %d and b = %d\n",a,b);
    return 0;
}