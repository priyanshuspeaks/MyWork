// Given an array containing elements from 1 to 10 except one element in this range is missing. Find the missing element.
// Note : This code works only when number are in serial asscending order.
#include<stdio.h>
int main() {
    int arr[9] = {1, 3, 4, 5, 6, 7, 8, 9, 10}; // Example array
    int n = 9; // Length of the array

    // Check for missing element in the sequence
    for (int i = 0; i < n - 1; i++) {
        if (arr[i] + 1 != arr[i + 1]) {
            // Found the missing element
            printf("Missing element is: %d\n", arr[i] + 1);
            return 0;
        }
    }

    // If no missing element is found, check if 1 or 10 is missing
    if (arr[0] != 1) {
        printf("Missing element is: 1\n");
    } else if (arr[n - 1] != 10) {
        printf("Missing element is: 10\n");
    } else {
        printf("No missing elements.\n");
    }

    return 0;
}