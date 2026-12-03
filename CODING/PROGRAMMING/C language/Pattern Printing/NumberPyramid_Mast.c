//    1
//   121
//  12321
// 1234321
// ...

#include<stdio.h>
int main(){
    int n;
    printf("Enter the number of rows : ");
    scanf("%d",&n);

    for (int i = 1; i <= n; i++) {
        // Print leading spaces
        for (int j = 1; j <= n - i; j++) {
            printf(" ");
        }
        // Print increasing numbers
        for (int j = 1; j <= i; j++) {
            printf("%d", j);
        }
        // Print decreasing numbers
        for (int j = i - 1; j >= 1; j--) {
            printf("%d", j);
        }
        printf("\n");
    }

    // Method #2:
    // for(int i=1; i<=n; i++){
        
    //     for(int j=1; j<=n-i; j++)
    //         printf(" ");

    //         for(int j=1; j<=i; j++)
    //         printf("%d",j);
            
    //         int a=i-1;
    //         for(int j=1; j<=i-1; j++){
    //         printf("%d",a--);
    //         }
    //         printf("\n");
    //     }
    
    // Method #3 (bakwaas):
    // int b;
    // for(int i=1; i<=n; i++){
    //     int a=1;
    //     for(int j=1; j<=n+i-1; j++){
            
    //         if(j<=n-i)
    //             printf(" ");
    //         else{
    //             if(j>n-i && j<=n){
    //             printf("%d",a);
    //             a++; 
    //             b =a-2;
    //             }
    //             else if(j>n){
    //                 printf("%d",b);
    //                 b--;
    //             }
    //         }
    //     }
    //     printf("\n");
    // }

    return 0;
}
