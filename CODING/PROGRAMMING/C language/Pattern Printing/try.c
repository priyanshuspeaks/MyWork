

#include<stdio.h>
int main(){
    int n,r;
    int sum =0;
    printf("Enter the number : ");
    scanf("%d",&n);
    while(n>=0){
         r=n%10;
        sum += r;
        n=n/10;
    }
    // for(int i=0; n>=0; i++){
       
    // }
    printf("%d",sum);
     return 0;   
    }