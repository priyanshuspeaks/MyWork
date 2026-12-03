#include <stdio.h>

int main() {
    int n;
    printf("Enter number of elements in the array: ");
    scanf("%d", &n);
    int arr[n];

    printf("Enter the elements in the array:\n");
    for (int i = 0; i < n; i++) {
        scanf("%d", &arr[i]);
    }

    // Selection Sort - Concept: Jo unsorted array h usme min element dhundo aur uske INDEX ko unsorted array k 1st element se swap krdo
    for (int i = 0; i < n - 1; i++) { // if n-1 elements are sorted then last element is also sorted
        // Here we are trying to find minimum element ka Index so that usko arr[i] <-> arr[min_indx] swap kr ske
        int min_indx = i;
        for (int j = i + 1; j < n; j++) { // j=i+1 bcoz arr[min_indx] se compare hoga to usko uske baad wale se he compare krenge na.  j<n bcoz hume last element tak jana hoga to find the minimum element and swap it with arr[i]
            if (arr[min_indx]>arr[j]) {
                min_indx = j;  // Track the index of the minimum element
            }
        }
        // Swap arr[min_indx] with arr[i] (1st element of unsorted array)
        int temp = arr[i];
        arr[i] = arr[min_indx];
        arr[min_indx] = temp;
    }

    printf("The sorted array is: ");
    for (int i = 0; i < n; i++) {
        printf("%d ", arr[i]);
    }
    return 0;
}