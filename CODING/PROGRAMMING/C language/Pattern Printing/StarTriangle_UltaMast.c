#include<stdio.h>

int main(){
    int n;
    printf("Enter number of rows : ");
    scanf("%d",&n);
    for(int i=1; i<=n; i++){
        for(int j =1; j<=i-1; j++){
            printf(" ");
    }  
    for(int j =1; j<=n-i+1; j++){
            printf("*");
    }
    printf("\n");  
}

// Method #2 (sir):
//     int nst = n;
//     int nsp = 0;
//     for(int i=1; i<=n; i++){
//         for(int j =1; j<=nsp; j++){
//             printf(" ");
//     }  
//     for(int j =1; j<=nst; j++){
//             printf("*");
//     }
//     nst--;
//     nsp++;
//     printf("\n");
// }


    return 0;
}