// print the sum of series : 1-2+3-5-6....upto n 
// Note : SOLVE WITHOUT USING LOOP

#include<stdio.h>
int main(){
    int n;
    printf("Enter the number n = ");
    scanf("%d",&n);

    int sum_even = -n/2;
    int sum_odd = (n+1)/2;
    if(n%2==0){
        printf("The sum of series is %d",sum_even);
        }
        else {
            printf("The sum of series is %d",sum_odd);
        }
        return 0;
    }
