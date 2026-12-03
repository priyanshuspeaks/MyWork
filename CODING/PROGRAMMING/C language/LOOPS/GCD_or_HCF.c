#include<stdio.h>
#include<stdbool.h>

int main(){
    int n,m;
    printf("Enter 1st number : ");
    scanf("%d",&n);
    printf("Enter 2nd number : ");
    scanf("%d",&m);
    int min;
    
    //to find minimum of n,m
    if(n<m) min = n;
    else min = m;

    int result;
    for(int i=1; i<=min;i++){
        if(n%i==0 && m%i==0){
            result =i;
        }
    }
        printf("GCD is : %d",result);
    return 0;
}