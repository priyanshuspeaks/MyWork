// If an array arr Contains n elements, then check if the given array is a palindrome or not.

// HINT : palindrome means left se likhu ya right se wo chiz waise he rhaige eg : 1,2,3,2,1
#include<stdio.h>
int main(){
    int n;
    printf("Enter the size of array : ");
    scanf("%d",&n);

    int arr[n];
    for(int i=0; i<n; i++){
        printf("Enter element number %d : ",i+1 );
        scanf("%d",&arr[i]);
    }

// Method #1 : most efficient and fast.
    for(int i = 0; i < n; i++){
        if(arr[i] != arr[n-1-i]){ //Exit the program as soon as it's not a palindrome
            printf("\nNo, Given array is not a Palindrome");
            return 0; // main function completely ends here so program ends here.
        }
    }
    printf("\nYes, Given array is a Palindrome");

// // Method #2: Good one
//     int count=0;
//     for(int i=0; i<n; i++){
//         if(arr[i] != arr[n-1-i]) count ++;
//     }
//     if(count==0) printf("\nYes,Given array is a Palindrome");
//     else printf("\nNo,Given array is not a Palindrome");

// // Method #3: slow and checking every element even if not necessary to check
    // int count=0;
    // for(int i=0; i<n; i++){
    //     if(arr[i] == arr[n-1-i]) count ++;
    // }
    // if(count==n) printf("\nYes,Given array is a Palindrome");
    // else printf("\nNo,Given array is not a Palindrome");
    
    return 0;
}