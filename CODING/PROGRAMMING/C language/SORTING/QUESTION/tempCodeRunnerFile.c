// Que- Given an array of integers, move all the zeros present in the array to the end while maintaining the relative order of the non-zero elements. (The order of all other elements should be same.)

#include<stdio.h>
int main(){
    int n;
    printf("Enter the size of the array: ");
    scanf("%d",&n);

    int arr[n];
    // int arr[] = {5,0,2,0,0,4,1,3,0,7};
    printf("Enter the elements of the array: ");
    for(int i=0;i<n;i++){
        scanf("%d",&arr[i]);
    }
    for (int i = 0; i < n - 1; i++) {  // Number of passes (Bubble Sort-like)
        for (int j = 0; j < n - 1 - i; j++) {  // Compare adjacent elements
            if (arr[j] == 0 && arr[j + 1] != 0) {  // Swap zero with next non-zero
                int temp = arr[j];
                arr[j] = arr[j + 1];
                arr[j + 1] = temp;
            }
        }
    }
    printf("The array after moving all zeros to the end is : ");
    for(int i=0; i<n; i++){
        printf("%d ",arr[i]);
    }
    return 0;
}