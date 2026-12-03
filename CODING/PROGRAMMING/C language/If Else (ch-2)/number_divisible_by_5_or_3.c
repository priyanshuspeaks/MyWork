#include<stdio.h>
int main(){
    int a;
    printf("Enter a number : ");
    scanf("%d",&a);

    if(a%3==0 || a%5==0){
        printf("the number is divisible by 5 or 3");
    }
    else {
        printf(" number is not divisible by 5 or 3");
    }

/* By if Else mothod:

    if(a%5==0){
        if (a%3==0){
    printf("The number is divisible by 5 and 3");
    }
    else {
        printf("The number is not divisible by 5 and 3");
    }
    }
    else{
        printf("The number is not divisible by 5 and 3");
    }
    return 0;

    */

    return 0;
}