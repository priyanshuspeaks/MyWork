// write a program that prints a hollow diamond pattern of stars. The program should read the number of rows from the user. The number of rows must be an odd number. If the user enters an even number, the program should keep reading the number of rows until the user enters an odd number. The program should then print a hollow diamond pattern of stars with the specified number of rows. The following examples show the expected output for different numbers of rows.
// Take n as input from the user.

// Take a look at the following examples:
//   *  
//   *  
// *****
//   *
//   *  

#include<stdio.h>
int main(){
    int n;
    
    printf("Enter the Odd number of rows : ");
    scanf("%d",&n);

    
    for (int i = 1; i <= n; i++) {
        for (int j = 1; j <= n; j++) {
            // Print star in the required positions
            if (j == n / 2 + 1 || i == n / 2 + 1) {
                printf("*");
            } else {
                printf(" ");
            }
        }
        printf("\n");
    }


// for(int i=1; i<=n; i++){
//         if(i==n/2+1){
//             for(int j=1; j<=n; j++){
//                 printf("*");
//             }
//         }
//         else{
//             for(int j=1; j<=n; j++){
//                 if(j==n/2+1){
//                     printf("*");
//                 }
//                 else{
//                     printf(" ");
//                 }
//             }
//         }
//         printf("\n");
//     }

//     return 0;
// }

       
    return 0;
}


//     