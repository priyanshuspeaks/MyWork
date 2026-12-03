#include<stdio.h>
int main(){
    int n; // itni baar lopp chalega
    printf("Enter a number : ");
    scanf("%d",&n);

    // AP - 4,7,10,13,16,.......upto n number of termns
    // we are now going to declare an extra variable
    int a = 4;

    for(int i=1; i<=n; i++){
        printf("%d ",a);
        a = a+3;
    }
    return 0; 
}