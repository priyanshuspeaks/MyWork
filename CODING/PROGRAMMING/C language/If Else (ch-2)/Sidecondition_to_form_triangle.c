#include<stdio.h>
int main(){
    int a,b,c;
    printf("Enter first number : ");
    scanf("%d",&a);
    printf("Enter second number : ");
    scanf("%d",&b);
    printf("Enter third number : ");
    scanf("%d",&c);

    if(a+b>c && b+c>a && a+c>b){ // all 3 condition should follow simultaneously
        printf("Triangle will exist");
    }
    else{
        printf("Triangle does not exist");
    }
    return 0;
}