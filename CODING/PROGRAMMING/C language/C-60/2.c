#include<stdio.h>
int main(){
    float cel;
    printf("Enter the temp in celsius : ");
    scanf("%f",&cel);
    float fer = ((9*cel)/5) + 32;
    printf("The temp in fahrenheit is : %f\n",fer);
    return 0;
}