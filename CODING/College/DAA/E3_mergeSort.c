#include <stdio.h>

// Merge two sorted parts:
// left...mid and mid+1...right
void merge(int arr[], int left, int mid, int right) {

    int i = left;
    int j = mid + 1;
    int k = 0;

    int temp[right - left + 1];

    // Pick the smaller element
    while (i <= mid && j <= right) {

        if (arr[i] <= arr[j]) {
            temp[k] = arr[i];
            i++;
        } 
        else {
            temp[k] = arr[j];
            j++;
        }

        k++;
    }

    // Copy remaining left elements
    while (i <= mid) {
        temp[k] = arr[i];
        i++;
        k++;
    }

    // Copy remaining right elements
    while (j <= right) {
        temp[k] = arr[j];
        j++;
        k++;
    }

    // Put sorted elements back into arr
    for (i = 0; i < k; i++) {
        arr[left + i] = temp[i];
    }
}

// Divide the array recursively
void mergeSort(int arr[], int left, int right) {

    // One element = already sorted
    if (left >= right)
        return;

    // Find middle
    int mid = left + (right - left) / 2;

    // Sort left half
    mergeSort(arr, left, mid);

    // Sort right half
    mergeSort(arr, mid + 1, right);

    // Combine sorted halves
    merge(arr, left, mid, right);
}

int main() {

    int arr[] = {8, 3, 5, 4, 7, 6, 1, 2};

    int n = sizeof(arr) / sizeof(arr[0]);

    mergeSort(arr, 0, n - 1);

    printf("Sorted array: ");

    for (int i = 0; i < n; i++) {
        printf("%d ", arr[i]);
    }

    return 0;
}