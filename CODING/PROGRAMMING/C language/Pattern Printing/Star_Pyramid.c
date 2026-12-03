#include <stdio.h>

int main(){
    int n;
    printf("Enter the number of rows : ");
    scanf("%d",&n);
    
    for(int i=1; i<=n; i++){
        for(int j=1; j<=n+i-1; j++){
            if(j<=n-i)
                printf(" ");
            else
                printf("*");
        }
        printf("\n");
    }

// Method #2:

    // for(int i=1; i<=n; i++){
    //     for(int j=1; j<=n-i; j++){
    //         printf(" ");
    //     }
    //     for(int j=1; j<=2*i-1; j++){  // 2*i-1 is the AP of number of stars in each row
    //         printf("*");
    //     }
    //     printf("\n");
    // }
    
    return 0;
}