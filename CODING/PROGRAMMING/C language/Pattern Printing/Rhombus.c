#include<stdio.h>
// 1,3,5,7...upto n terms
int main(){
    int n;
    printf("Enter the rows length of Parallelogram : ");
    scanf("%d",&n);
    for(int i=1; i<=n; i++){
        for(int j=1; j<=n-i; j++){
            printf(" ");
        }
        for(int j=1;j<=n;j++){
        printf("%c",'*');
        }
        printf("\n");
    }
    
    return 0;
}