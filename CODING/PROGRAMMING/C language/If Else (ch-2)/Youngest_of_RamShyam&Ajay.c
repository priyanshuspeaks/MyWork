#include<stdio.h>
int main(){
    int a,b,c,d;
    printf("Enter Ram age : ");
    scanf("%d",&a);
    printf("Enter Shyam age : ");
    scanf("%d",&b);
    printf("Enter : Ajay age : ");
    scanf("%d",&c);

    // int min = a;
    // if(b<min) min = b;
    // if(c<min) min = c;

    // printf("Youngest of Ram, Shyam and Ajay is : %d\n",min);
    
    if(a<b && a<c){
        printf("Ram is youngest");
    }
    else if(b<a && b<c){
        printf("Shyam is youngest");
    }
    else  printf("Ajay is youngest");

    return 0;
}