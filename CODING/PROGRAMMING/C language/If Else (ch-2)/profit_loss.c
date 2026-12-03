#include<stdio.h>

int main(){
    float cp,sp;
    

    printf("Enter cost price : ");
    scanf("%f",&cp);
    printf("Enter selling price : ");
    scanf("%f",&sp);
    float p,l;

    p = sp-cp;
    l = cp-sp;

    if(sp>cp) {
        printf("\nSeller has made PROFIT");
        printf("\nAnd the profit is %f",p);
    }
    else if (sp<cp) {
        printf("\nSeller has made LOSS");
        printf("\nAnd the loss is %f",l);
    }
    else {
        printf("No profit or loss");
    }

    return 0;
}