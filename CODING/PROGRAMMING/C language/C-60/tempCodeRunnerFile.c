#include<stdio.h>
int main(){
    int n;
    printf("Enter a number : ");
    scanf("%d",&n);
    // n <=50 ? printf("ohh No %d",n) : printf("ohh Yes %d",n);
   (n%4==0 && n%100!=0) || n%400==0 ? printf("Leap Year") : printf("Not a Leap Year");
    return 0;
}