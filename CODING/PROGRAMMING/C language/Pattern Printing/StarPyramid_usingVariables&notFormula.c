// write a program to print the following pattern using variables and not using formula
//     *
//    ***
//   *****
//  *******

#include<stdio.h>

int main(){
    
    int a =1; // extra variable used for stars print
    int b =3; // extra variable used for spaces print

    for(int i=1; i<=4; i++){
        for(int j=1; j<=b; j++){ // for spaces
            printf(" ");
        }b=b-1;
        for(int j=1; j<=a; j++){ // for stars
            printf("*");  
        }a=a+2;

        printf("\n");
    }
    
    return 0;
}