#include<stdio.h>
int main(){
    int j;
    // printf("\n%d",j);

    /* Dekho yha oe ye ho rha h ke jab variable ko value
    asign nhi kiya gya ho to computer aapne aap ek value
    le lete h jo uske computer system ke marji hogi wo
    le skta h usse he GARBAGE Value bolte h 

    if u want to find that garbage value to uppar wala printf ko chalao
    and niche wale wale ko comment kr do */
    
    while(j<=10){
        printf("\n%d",j);
        j=j+1;
    }
    return 0;
}