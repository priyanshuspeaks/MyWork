#include<stdio.h>
#include<math.h>

int main(){
    int a;
    printf("Enter a Number = ");
    scanf("%d",&a);
    int b;
    printf("Select the root of unity = ");
    scanf("%d",&b);

    float p = 1.0/b;
    float A = pow(a,p);
    printf("Square root of %d is %f : ",a,A);
    return 0;
}