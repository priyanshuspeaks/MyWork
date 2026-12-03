#include <stdio.h>

// Iterative Linear Search
int linearsearch(int arr[], int n, int key){
    for(int i = 0; i < n; i++){
        if(arr[i] == key) return i;
    }
    return -1;
}

// Recursive Binary Search
int binarysearch(int arr[], int low, int high, int key){
    if(low > high) return -1;
    
    int mid = low + (high - low) / 2;
    
    if(arr[mid] == key) return mid;
    if(arr[mid] > key) return binarysearch(arr, low, mid - 1, key);
    return binarysearch(arr, mid + 1, high, key);
}

int main(){
    int n, key;

    printf("Enter number of elements: ");
    scanf("%d", &n);

    int arr[n];
    printf("Enter %d sorted elements:\n", n);
    for(int i = 0; i < n; i++){
        scanf("%d", &arr[i]);
    }

    printf("Enter element to search: ");
    scanf("%d", &key);

    // Iterative Linear Search
    int ls_index = linearsearch(arr, n, key);
    if(ls_index != -1){
        printf("[Linear Search] Element found at index %d\n", ls_index);
    } else {
        printf("[Linear Search] Element not found\n");
    }

    // Recursive Binary Search
    int bs_index = binarysearch(arr, 0, n - 1, key);
    if(bs_index != -1){
        printf("[Binary Search] Element found at index %d\n", bs_index);
    } else {
        printf("[Binary Search] Element not found\n");
    }

    return 0;
}