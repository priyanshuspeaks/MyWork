#include<stdio.h>
int main(){
    int n,m;
    printf("enter Number of rows : ");
    scanf("%d",&n);
    printf("enter Number of columns : ");
    scanf("%d",&m);
    // *********.....upto n no of stars

for(int i=1; i<=m; i++){ // oupter loop -> for m no of rows
    for(int i =1; i<=n; i++){ // inner loop -> for n no of stars in each row
        printf("*");
    }
    printf("\n"); // after each row print new line
}
    return 0;
}
