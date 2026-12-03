#include<stdio.h>

int stair(int n){
    if(n==1 || n==2) return n;
    return stair(n-1) + stair(n-2);
}
int main(){
    int n;
    printf("Enter a number : ");
    scanf("%d",&n);
    printf("%d",stair(n));
    return 0;
}
//For n=5, possibility:
// 11111
// 1112
// 1121
// 1211
// 2111
// 122
// 212
// 221
