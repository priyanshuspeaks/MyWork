#include<stdio.h>
int main(){
    int a,b,c,d;
    printf("Enter first number : ");
    scanf("%d",&a);
    printf("Enter second number : ");
    scanf("%d",&b);
    printf("Enter third number : ");
    scanf("%d",&c);

    if(a>b){ // b is out of race here
        if(a>c){
            printf("%d is the largest",a);
        }
        else{ // mtlb c>a
            printf("%d is the largest",c);
        }
    }
    else{ // since above "if condn" where wrong than concludes that a<b that means a is already out of race, now comparision will be on b and c
        if(c>b){
            printf("%d is the largest",c);
        }
        else{ // mtlb 
            printf("%d is the largest",b);
        }
    }
    return 0;
}