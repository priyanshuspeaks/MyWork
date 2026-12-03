//take +ve integer input and tell if it is divisible by 5 or not
#include<stdio.h>
int main(){
    int n;
    printf("Enter number");
    scanf("%d",&n);
    if(n%5 == 0){
        printf("yes,%d is divisible by 5",n);
    }
    
    else{
        printf("No,%d is not divisible by 5",n);
    }

    return 0;
}