#include<stdio.h>
int main(){
    int n,m;
    printf("enter the length for Sq. pattern : ");
    scanf("%d",&n);
    // *********.....upto n no of stars

for(int i=1; i<=n; i++){ // oupter loop -> for n no of rows
    for(int i =1; i<=n; i++){ // inner loop -> for n no of stars in each row
        printf("*");
    }
    printf("\n"); // after each row print new line
}
    return 0;
}
