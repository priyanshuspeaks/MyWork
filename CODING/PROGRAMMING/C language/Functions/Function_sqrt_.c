#include<stdio.h>
#include<math.h> // library which contains math functions.

int main(){
    int n;
    printf("Enter the number : ");
    scanf("%d",&n);
    float root = sqrt(n);
    printf("square root is %f",root);

    int power = pow(n,2);
    printf("\n power is %d",power);
    return 0;
}