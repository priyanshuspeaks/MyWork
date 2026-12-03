// 1 1 2 3 5 8 13 21 34 55 89 ..... 
#include<stdio.h>

int fibo(int n){
    if(n==1 || n==2) return 1;
    return fibo(n-1) + fibo(n-2);
}

int main(){
    int n;
    printf("Enter a number : ");
    scanf("%d",&n);
    int Ans = fibo(n);
    printf("%d",Ans);
    return 0;
}