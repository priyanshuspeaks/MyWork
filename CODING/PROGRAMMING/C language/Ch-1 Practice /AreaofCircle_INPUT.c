#include<stdio.h>
int main(){
    float radius;
    printf("Enter Radius = ");
    scanf("%f",&radius);
    float pi,Radius,Area;
    pi = 3.1415;
    Area = pi * radius * radius;
    printf("Area of the Circle is %f",Area);
    return 0;
}