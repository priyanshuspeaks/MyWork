// HCF / GCD is the highest common factor of the two number.
// HCF can not exceed the smallest of the two number for which we are finding hcf
// If HCF of the two number is 1,than two number are called COPRIME of each other.

#include<stdio.h>

int min(int a, int b){ // this is to find min no bw n & m
    if(a<b) return a;
    else return b;
}

int gcd(int a, int b){
    int hcf;
    for(int i=1; i<=min(a,b); i++){
        if(a%i==0 && b%i==0){
            hcf = i;
        }
    }

    for (int i=min(a,b); i>=1; i--){
        if(a%i==0 && b%i==0){
            hcf = i;
            break;
        }
    }
    return hcf;
}

int main(){
    int a;
    printf("Enter 1st number : ");
    scanf("%d",&a);
    int b;
    printf("Enter 2nd number : ");
    scanf("%d",&b);

    int hcf = gcd(a,b);
    printf("The HCF / GCF of %d and %d is : %d",a,b,hcf);
    return 0;
}