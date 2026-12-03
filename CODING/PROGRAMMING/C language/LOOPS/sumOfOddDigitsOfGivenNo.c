#include<stdio.h>
int main(){
    int n;
    printf("Enter a number : ");
    scanf("%d",&n);

    int sum = 0;
    int r; // last digit of the number given by user
    while(n!=0){
        r = n % 10;
        if(r%2!=0){
          sum = sum + r;  
        }
        n = n/10;
    }
    printf("The sum of digits is %d",sum);
    return 0;
}