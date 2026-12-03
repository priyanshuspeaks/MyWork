// write a C program to print the following pattern:
// take n as input from the user according to which the pattern will be printed.
// 1
// 0 1
// 1 0 1
// 0 1 0 1

#include<stdio.h>

int main(){
    int n;
    printf("Enter the number of rows : ");
    scanf("%d",&n);

    // // Method #1:
    for (int i = 1; i <= n; i++) {
        for (int j = 1; j <= i; j++) {
            // Print 1 if (i + j) is even, otherwise print 0
            if ((i + j) % 2 == 0)
                printf("1 ");
            else
                printf("0 ");
        }
        printf("\n");
    }

    // Method #2:
    
    // int a;
    // for (int i = 1; i <= n; i++) {
    //     if(i%2!=0)
    //     a=1;
    //     else
    //     a=0;
    //     for (int j = 1; j <= i; j++) {
    //         printf("%d ",a);
    //         if(a==1)
    //         a=0;
    //         else
    //         a=1;
    //     }
    //     printf("\n");
    // }

    // Method #3:

    // for(int i=1; i<=n; i++){
    //     if(i%2!=0){
    //         for(int j=1; j<=i; j++){
    //             if(j%2!=0)
    //                 printf("1 ");
    //             else
    //                 printf("0 ");
    //         }
    //     }
    //     else {
    //         for(int j=1; j<=i; j++){
    //             if(j%2!=0)
    //                 printf("0 ");
    //             else
    //                 printf("1 ");
            
    //         }
    //     }
    //     printf("\n");
    // }

    return 0;
}