#include<stdio.h>

int main(){
    int n;
    printf("Enter the number of rows : ");
    scanf("%d",&n);

    // Printing the first half: 1234
    for (int i = 1; i <= n; i++) {
        printf("%d", i);
    }

    // Printing the second half: 321
    for (int i = n - 1; i >= 1; i--) {
        printf("%d", i);
    }
        printf("\n");

    for (int i = 1; i <= n-1; i++) {
        for(int j=1; j<=n-i; j++){
            printf("%d",j);
        }
        for(int j=1; j<=2*i-1; j++){
            printf(" ");
        }
        for(int j=n-i; j>=1; j--){
            printf("%d",j);
        }
        printf("\n");
    }
    return 0;
}