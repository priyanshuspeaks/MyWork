// write a program to print the following pattern
// 1
// 13
// 135
// 1357
#include<stdio.h>

int main(){
int n;
printf("Enter number of rows : ");
scanf("%d",&n);

    // for(int i=1; i<=n; i++){
    //     for(int j=1; j<=2*i-1; j=j+2){
    //         printf("%d ",j);
    //     }
    //     printf("\n");
    // }

    for(int i=1; i<=n; i++){
        for(int j=1; j<=2*i; j++){
            if(j%2!=0){
                printf("%d ",j);
            }
        }
        printf("\n");
    }

    return 0;
}