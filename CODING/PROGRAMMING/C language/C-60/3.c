#include<stdio.h>
int main(){

    // swapping two numbers without using third variable
    int x,y;
    printf("Enter two numbers : ");
    scanf("%d %d",&x,&y);
    int temp = x;
    x = y;
    y = temp;
    printf("The swapped numbers are : %d %d\n",x,y);

    // swapping two numbers without using third variable
    int a,b;
    printf("Enter two numbers : ");
    scanf("%d %d",&a,&b);
    a = a + b; 
    b = a- b;
    a = a - b;
    printf("The swapped numbers are : %d %d\n",a,b);
    return 0;
}