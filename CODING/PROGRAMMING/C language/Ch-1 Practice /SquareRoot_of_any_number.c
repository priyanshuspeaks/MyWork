#include<stdio.h>
#include<math.h>

int main(){
    int a;
    printf("Enter a Number");
    scanf("%d",&a);
    float p = 1.00/2;
    float A = pow(a,p);
    printf("Square root of %d is %f",a,A);
    return 0;
}