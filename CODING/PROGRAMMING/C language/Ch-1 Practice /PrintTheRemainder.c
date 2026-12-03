// Take 2 integer input, a and b : a>b, and find the remainder when a is divisible by b & also print the remainder
#include<stdio.h>
int main(){
    int a,b;
    printf("Enter 1st number");
    scanf("%d",&a);
    printf("Enter 2nd number");
    scanf("%d",&b);
    int q = a/b;
    int r = a - b*q;
    // OR you can do this to skip this formula:
    // r = a % b;
    // here % is Modulo means that remainder when a is divisible by b
    printf("The remainder when %d is divided by %d is : %d ",a,b,r);
    return 0;
}