#include<stdio.h>

int main(){
    int x;
    printf("Enter Number : ");
    scanf("%d",&x);
    if(x>9 && x<100){
        printf(" Yes, a 2 digit number");
    }
    else{
        printf("No, not a 2 digit number");
    }


    return 0;
}