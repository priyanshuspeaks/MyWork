#include<stdio.h>

int main(){
    int n;
    printf("Enter the number of rows : ");
    scanf("%d",&n);

    for(int k=1; k<=2*n-1; k++){
            printf("%c",(k+64));
        }
        printf("\n");

    for (int i = 1; i <= n-1; i++) {
        for(int j=1; j<=n-i; j++){
            printf("%c",j+64);
        }
        for(int j=1; j<=2*i-1; j++){
            printf(" ");
        }
        for(int j=n+i; j<=2*n-1; j++){
            printf("%c",j+64);
        }
        printf("\n");
    }

    // Method #2:

    // int nst = n; // number of stars
    // int nsp = 1; // number of spaces
    
    // for(int i=1; i<=2*n+1; i++){
    //   printf("*");
    //  }
    //  printf("\n");

    // for(int i=1; i<=n; i++){
    //     for(int j=1; j<=nst; j++){
    //         printf("*");
    //     }
    //     for(int j=1; j<=nsp; j++){
    //         printf(" ");
    //     }
    //     for(int j=1; j<=nst; j++){
    //         printf("*");
    //     }
    //     nst--;
    //     nsp+=2;
    //     printf("\n");
    // }

    return 0;
}