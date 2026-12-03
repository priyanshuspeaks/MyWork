// Write a program to print the following pattern:
// A B C D
// A B C D
// A B C D
// A B C D
//or
// A B
// A B
// based on user input n

#include<stdio.h>
int main(){
    int n;
    printf("Enter number of rows : ");
    scanf("%d",&n);
    
    for(int i=1; i<=n; i++){
            int a = 65;
        for(int j=1; j<=n; j++){
            printf("%c ",a);
            a++;
        }
        printf("\n");
    }
    return 0;
}