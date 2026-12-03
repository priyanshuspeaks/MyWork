#include<stdio.h>
void pattern(int n){
    int mid = n/2 +1;
    for(int i=1; i<=mid; i++){ // till middle row
        for(int j=1; j<=n-i; j++) printf(" ");
        for(int k=1; k=2*i-1; k++) printf("*");
        printf("\n");
    }

    for(int i=1; i<mid; i++){ // jo baki bacha hua row h uskeliye
        for(int j=1; j<=i; j++) printf(" ");
        for(int k=n-2*i; k>=1; k--) printf("*");
        printf("\n");
    }
}
int main(){
    int n;
    printf("Enter No. of rows : ");
    scanf("%d",&n);
    pattern(n);
}



// for(int i=1; i<mid; i++){
//         for(int j=1; j<=mid; j++){
//             if(j!=mid) printf(" ");
//             else printf("*");
//         }
//         printf("\n");
//     }

//     // mid i row
//     for(int i=1; i<=n; i++) printf("*");
//     printf("\n");

//     // bottom part
//     for(int i=1; i<mid; i++){
//         for(int j=1; j<=mid; j++){
//             if(j!=mid) printf(" ");
//             else printf("*");
//         }
//         printf("\n");
//     }

