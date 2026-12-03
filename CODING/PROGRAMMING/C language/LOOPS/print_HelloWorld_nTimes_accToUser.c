#include<stdio.h>
int main(){
    int n;
    printf("Enter a number : ");
    scanf("%d",&n);

    for(int i=1; i<=n; i=i+1){ // yha jo i hai uska information for ke bahar nhi hone wala bcoz i ko declare for k andar kiya gya h. same chiz if, else me bhe hota h
        printf("Hello World\n");
    }
    return 0;
}