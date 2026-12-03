// print the sum of series : 1-2+3-5-6....upto n 
// Note : SOLVE WITHOUT USING LOOP

#include<stdio.h>
int main(){
    int n;
    printf("Enter the number n = ");
    scanf("%d",&n);

    
    
    if(n%2==0){
        int sum = -n/2;
        printf("The sum of series is %d",sum);
        }
        else {
            int sum = (n+1)/2;
            // or int sum = -n/2 + n;
            printf("The sum of series is %d",sum);
        }
        return 0;
    }
