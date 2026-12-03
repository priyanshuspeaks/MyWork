// Space time complexity means having space complexity and time complexity
// means code should be time efficient and space (storage) efficient

// This code is time and space efficient both:

#include<stdio.h>
int main(){
    int n;
    printf("Enter no. of elements in a array : ");
    scanf("%d",&n);

    int arr[n];
    int sum = 0;
    printf("Enter 1 to n numbers in any order with one duplicate element :\n");
    for(int i=0; i<n; i++){
        scanf("%d",&arr[i]);
        sum += arr[i];
    }
    int n_sum= (n-1)*n/2; //If you enter n = 5, you are expecting 5 numbers, but ideally, the input should contain numbers from 1 to 4 (with one duplicate).
   
    int duplicate = sum - n_sum;
    printf("The Duplicate element is %d",duplicate);
    return 0;
}