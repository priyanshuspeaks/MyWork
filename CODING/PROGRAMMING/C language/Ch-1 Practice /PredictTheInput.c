// Through this we can learn that we can declare multiple variables in printf or scanf
#include<stdio.h>
int main(){
    int p,q;
    printf("Enter values of p and q : ");
    scanf("%d %d",&p,&q);
    printf("p = %d q = %d",p,q);
    return 0;
}