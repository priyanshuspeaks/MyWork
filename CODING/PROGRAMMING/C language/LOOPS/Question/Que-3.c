// print the sum of series : 1-2+3-5-6....upto n 
#include<stdio.h>
int main(){
    int n;
    printf("Enter a number n = ");
    scanf("%d",&n);
    int sum=0;
    int y;

    for(int i=1; i<=n; i++){
        if(i%2==0) 
            y = i * -1;
        else y=i;
        sum = sum + y;
/* ANOTHER WAY :
        if(n%2==0) sum = sum - i;
        else sum = sum + i;  */
    }
    printf("The sum of series upto n = %d is %d",n,sum);
    return 0;
}