#include<stdio.h>

void inc(int x, int n){
    if(x>n) return; // base case
    printf("%d\n",x); // code
    inc(x+1,n); // call
}
int main(){
    int n;
    printf("Enter a number : ");
    scanf("%d",&n);
    
    inc(1,n); 
    return 0;
}