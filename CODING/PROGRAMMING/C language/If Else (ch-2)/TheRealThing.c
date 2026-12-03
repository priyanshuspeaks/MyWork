#include<stdio.h>
int main(){
    int a;
    char ch = 'a';
    if(3+2%5)
        printf("This works\n");
    if(a==10)
        printf("Even this works\n");
    if(-5)
        printf("Surprisingly even this works\n");
    if(ch)
        printf("Uufff this works as well\n");
    if(ch=='p')
        printf("This does not work");
    return 0;
}