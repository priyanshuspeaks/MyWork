// Display this GP- 100,50,25....upto all terms which are positive
#include<stdio.h>
int main(){
    float a =100;
    float b = 0.5;
    int n;
    printf("Enter the number,n : ");
    scanf("%d",&n);

    // Method #1
    for(int i=1; i<=n; i++){
        printf("%f ",a);
        a = a*b;
    }
    return 0;
}