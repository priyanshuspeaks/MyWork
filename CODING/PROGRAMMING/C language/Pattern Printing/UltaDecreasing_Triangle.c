#include<stdio.h>

int main(){
    int n;
    printf("Enter number of rows : ");
    scanf("%d",&n);

    for(int i=n; i>=1; i--){
        for(int j=1; j<=i; j++){
            printf("*");
        }
        printf("\n");
    }

// Method #2 :
    // for(int i=1; i<=n; i++){
    //     for(int j=1; j<=n+1-i; j++){  // ** Note: i+j=n+1 
    //         printf("*");
    //     }
    //     printf("\n");
    // }

//Method #3 :
    // int a=n;
    // for(int i=1; i<=n; i++){
    //     for(int j=1; j<=a; j++){
    //         printf("*");
    //     }
    //     a--;
    //     printf("\n");
    // }

    return 0;
}