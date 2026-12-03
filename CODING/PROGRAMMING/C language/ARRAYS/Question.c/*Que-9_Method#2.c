// Given an array containing elements from 1 to 10 except one element in this range is missing. Find the missing element.
#include<stdio.h>
int main(){
    int arr[9] = {1, 2, 3, 4, 5, 6, 7, 8, 9}; // Example array
    int n = 10; // Length of the array
    int sum = 0;
    for (int i = 0; i < n-1; i++) sum = sum + arr[i];
    
            int sum2 = (n*(n+1))/2;
            int diff = sum2 - sum;
            if(diff==0) printf("No missing element found");
            else printf("Missing element is : %d", diff);
            return 0;
}