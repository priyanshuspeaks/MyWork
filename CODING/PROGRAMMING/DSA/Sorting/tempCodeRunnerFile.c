#include<stdio.h>
int main(){
    int n;
    scanf("%d",&n);
    int mid = n%2 +1;
    for(int i=0; i<=n; i++){
        for(int j=0; j<=i; j++){
            if(i!=mid && j!=mid) printf(" ");
            if(i!=mid && j==mid) printf("*");
            if(i==mid) printf("*");
        }
        printf("\n");
    }
}