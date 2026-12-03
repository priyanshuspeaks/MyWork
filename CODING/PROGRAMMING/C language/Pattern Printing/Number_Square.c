#include<stdio.h>
int main(){
    int n,m;
    printf("enter Number  : ");
    scanf("%d",&n);
    // *********.....upto n no of stars

for(int i=1; i<=n; i++){ // no of rows -> i as convention
    for(int j =1; j<=n; j++){ // no of stars in each row -> j as convention
        printf("%d",j);
    }
    printf("\n"); // after each row print new line
}
    return 0;
}
