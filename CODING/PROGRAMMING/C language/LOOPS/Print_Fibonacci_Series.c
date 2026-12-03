#include<stdio.h>
int main(){
    int n;
    int a = 1, b=1, sum;
    printf("Enter a number : ");
    scanf("%d",&n);
    printf("\nThe Fibonacci series upto %d terms will be :",n);
    printf("\n%d %d ",a,b);
    

    for(int i=1; i<=(n-2); i++){
        sum = a + b;
        printf("%d ",sum);
        b = a;
        a = sum;
    }
    /* for (int i = 1; i <= n - 2; ++i) {
        nextTerm = t1 + t2;
        printf("%d, ", nextTerm);
        t1 = t2;
        t2 = nextTerm;
    }*/
    return 0;
}