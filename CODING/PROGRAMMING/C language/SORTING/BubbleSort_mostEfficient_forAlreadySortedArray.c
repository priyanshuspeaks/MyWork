#include <stdio.h>
#include <stdbool.h>

int main() {
    int n;
    printf("Enter the number of elements: ");
    scanf("%d", &n);

    int arr[n];
    printf("Enter the elements: ");
    for (int i = 0; i < n; i++) {
        scanf("%d", &arr[i]);
    }

    bool flag = false;  // To check if any swaps occur
    for (int i = 0; i < n - 1; i++) {
        flag = false;  
        for (int j = 0; j < n - 1 - i; j++) {
            if (arr[j] > arr[j + 1]) {
                int temp = arr[j];
                arr[j] = arr[j + 1];
                arr[j + 1] = temp;
                flag = true;  
            }
        }
        if (!flag) {  // If no swaps happened, array was sorted
            // Reverse the array
            for (int k = 0; k < n / 2; k++) {
                int temp = arr[k];
                arr[k] = arr[n - 1 - k];
                arr[n - 1 - k] = temp;
            }
            printf("Array was already sorted. Reversed array: ");
            break;
        }
    }

    // Print the final result
    for (int i = 0; i < n; i++) {
        printf("%d ", arr[i]);
    }

    return 0;
}