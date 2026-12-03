#include<stdio.h>

int power(int a, int b){ 
    if(b==0) return 1; // or if(b==1) return a;
    int ans = a * power(a,b-1);
    return ans;
}

int main(){
    int a;
    printf("Enter the base : ");
    scanf("%d",&a);
    int b;
    printf("Enter the base : ");
    scanf("%d",&b);
    int p = power(a,b);
    printf("%d raised to the power %d is %d",a,b,p);
    return 0;
}