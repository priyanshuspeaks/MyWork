#include<stdio.h>
#include<math.h>

int main(){
    int n;
    printf("Enter a number : ");
    scanf("%d",&n);
    
    int sum = 0;
    int original = n; // to store original value of n
    int digits = 0; // to find how many number of digits are 

    int temp=n;
    while(temp>0){
        digits++;
        temp = temp/10;
    }

    for(int i=0; n>0; i++){
        int r = n%10;
        sum += pow(r,digits);
        n = n/10;
    }
    if(sum==original) printf("YES,Given number is an Armstrong Number");
    else printf("NO,Given number is not an Armstrong Number");
    return 0;
}