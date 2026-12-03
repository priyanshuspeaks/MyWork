#include<stdio.h>
int main(){
    float P,R,T,SI;
    printf("Enter Principal amount : ");
    scanf("%f",&P);
    printf("Enter Rate of interest : ");
    scanf("%f",&R);
    printf("Enter Time period : ");
    scanf("%f",&T);
    SI = P*R*T/100;
    printf("%f",SI);
    return 0;
}