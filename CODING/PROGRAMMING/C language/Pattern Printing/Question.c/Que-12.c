#include<stdio.h>
int main(){
    int n;
    printf("Enter the number of rows : ");
    scanf("%d",&n);
    for (int i = 1; i <= n; i++) {
        int a=65;
        // Print leading spaces
        for (int j = 1; j <= n - i; j++) {
            printf(" ");
        }
        // Print increasing numbers
        for (int j = 1; j <= i; j++) {
            printf("%c", a);
            a++;
        }
        int b=a-2;
        // Print decreasing numbers
        for (int j = i - 1; j >= 1; j--) {
            printf("%c", b);
            b--;
        }
        printf("\n");
    }
    return 0;
    }