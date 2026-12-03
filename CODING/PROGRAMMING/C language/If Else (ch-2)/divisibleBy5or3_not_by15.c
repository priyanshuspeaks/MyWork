#include<stdio.h>

int main(){
    int a;
    printf("Enter a positive integer : ");
    scanf("%d",&a);

    if(a%5==0 || a%3==0) {
        if(a%15==0) {
            printf("The number is divisible by 15"); // This tells that the number is divisible by 5 and 3 both as well
        }
        else {
    printf("The number is divisible by 5 or 3 but not divisible by 15");
}
    }
    else {
    printf("The number is neither divisible by 5 or 3 nor by 15");
}

// Method #2;
    // if (a % 15 == 0) {
    //     printf("The number is divisible by 15.\n");
    // } 
    // else if (a % 5 == 0 || a % 3 == 0) {
    //     printf("The number is divisible by 5 or 3 but not by 15.\n");
    // } 
    // else {
    //     printf("The number is neither divisible by 5 or 3 nor by 15.\n");
    // }
return 0;
}