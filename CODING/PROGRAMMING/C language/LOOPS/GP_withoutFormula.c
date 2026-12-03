#include<stdio.h>
int main(){
    int n; // itni baar lopp chalega
    printf("Enter a number : ");
    scanf("%d",&n);

    // AP - 1,2,4,8,16,32,.......upto n number of termns
    // we are now going to declare an extra variable
    int a = 1;

    for(int i=1; i<=n; i++){
        printf("%d ",a);
        a = a*2;
    }
    return 0; 
}