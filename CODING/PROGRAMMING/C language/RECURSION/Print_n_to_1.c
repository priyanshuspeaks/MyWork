#include<stdio.h>

void dec(int n){
    if(n==0) return; // base case
    printf("%d\n",n); // code
    dec(n-1); // call
}
int main(){
    int n;
    printf("Enter a number : ");
    scanf("%d",&n);
    
    dec(n); 
    return 0;
}