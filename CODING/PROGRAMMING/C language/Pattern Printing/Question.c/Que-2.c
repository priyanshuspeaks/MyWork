// write a program to print the following pattern
// ****
// ***
// **
// *
#include<stdio.h>

int main(){
    int n;
    for(int i=n; i>=4; i--){
        for(int j =1; j<=i; j++){
            printf("*");
    }  
    printf("\n");  
}
    return 0;
}