#include<stdio.h>

int fact(int x){
    int product = 1;
    for(int i=1; i<=x; i++)
        product = product * i;
        return product;
}

int ncr(int n, int r){
    int calculate = fact(n)/(fact(r) * fact(n-r));
    return calculate;
}

int npr(int n, int r){
    int calculate = fact(n)/fact(n-r);
    return calculate;
}

int main(){
    int n;
    printf("Enter n : ");
    scanf("%d",&n);
    int r;
    printf("Enter r : ");
    scanf("%d",&r);

    printf("Factorial is : %d", fact(n));
    printf("\n");
    printf(" ncr is %d",ncr(5,3));
    printf("\n");
    printf(" npr is %d",npr(5,3));
    return 0;
}