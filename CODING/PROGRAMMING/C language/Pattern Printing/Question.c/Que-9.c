// write a program to print the following pattern
// take n as input from the user according to which the pattern will be printed
//    A
//   AB
//  ABC
// ABCD

#include <stdio.h>

int main(){
    int n;
    printf("Enter the number of rows : ");
    scanf("%d",&n);
    
    for(int i=1; i<=n; i++){
        int a =65;
        for(int j=1; j<=n; j++){
            if(j<=n-i)
                printf(" ");
            else
                printf("%c",a++);
        }
        printf("\n");
    }
    
    return 0;
}