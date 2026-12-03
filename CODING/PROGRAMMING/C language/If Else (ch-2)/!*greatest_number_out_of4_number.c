#include<stdio.h>
int main(){
    int a,b,c,d;
    printf("Enter first number : ");
    scanf("%d",&a);
    printf("Enter second number : ");
    scanf("%d",&b);
    printf("Enter third number : ");
    scanf("%d",&c);
    printf("Enter fourth number : ");
    scanf("%d",&d);

    int max = a; // Assume first number is the largest

    if (b > max) max = b;
    if (c > max) max = c;
    if (d > max) max = d;

    printf("%d is the greatest\n", max);
    
    // if(a>b && a>c && a>d){
    //     printf("%d is the greatest",a);
    // }
    // else if(b>a && b>c && b>d){
    //     printf("%d is the greatest",b);
    // }
    // else if(c>a && c>b && c>d){
    //     printf("%d is the greatest",c);
    // }
    // else{
    //     printf("%d is the greatest",d);
    // }
    return 0;
}