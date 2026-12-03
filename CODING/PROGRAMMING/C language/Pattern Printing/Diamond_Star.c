#include<stdio.h>

int main(){
    int n;
    printf("Enter the odd number of rows : ");
    scanf("%d",&n);

// Method #1 :
    int nst = 1; // number of stars
    int nsp = n/2; // number of spaces
    
    for(int i=1; i<=n; i++){
        for(int j=1; j<=nsp; j++){ // spaces
            printf(" ");
        }
        for(int j=1; j<=nst; j++){ // stars
            printf("*");
        }
        if(i<=n/2){
            nsp--;
            nst+=2;
        }
        else{
            nsp++;
            nst-=2;
        }
        printf("\n");
    }

// Method #2 (mine) :

    // int p=n/2+1; // p is the number of rows in the upper triangle part of the diamond
    // int q=n/2; // q is the number of rows in the lower triangle part of the diamond

    // for(int i=1; i<=p; i++){ // upar wale triangle part k liye
    //     for(int j=1; j<=p-i; j++){
    //         printf(" ");
    //     }
    //     for(int j=1; j<=2*i-1; j++){
    //         printf("*");
    //     }
    //     printf("\n");
    // }

    // for(int i=1; i<=q; i++){ // niche wale triangle part k liye
    //     for(int j=1;j<=i; j++){
    //         printf(" ");
    //     }
    //     for(int j=1; j<=n-2*i; j++){ // niche wale triangle ke phyle row m star ka phyla term n-2 hoga (see the pattern). Now for niche wala triangle we have a=n-2 & d=-2 so Tn=a+(m-1)d where m ko last m i se replace kr dena.
    //         printf("*");
    //     }
    //     printf("\n");
    // }
    return 0;
}