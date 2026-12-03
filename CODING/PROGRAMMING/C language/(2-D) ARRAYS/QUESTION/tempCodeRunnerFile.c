// Print transpose of a matrix

#include <stdio.h>

int main() {
    int n;
    printf("Enter number of rows/columnsof matrix : ");
    scanf("%d",&n);
    int arr[n][n]; // inputed Array

    for (int i = 0; i < n; i++) {
        for (int j = 0; j < n; j++) {
            printf("arr[%d][%d] = ", i, j);
            scanf(" %d", &arr[i][j]); 
        }
    }
    for(int i=0; i<n; i++){ // storing values to transpose matrix
        for(int j=i; j<n; j++){
            int temp = arr[i][j];
            arr[i][j] = arr[j][i];
            arr[j][i] = temp;
        }
    }

    // Display the Reverse Array
    printf("\nThe transpose of the array is:\n");
    for (int i = 0; i < n; i++) { // r <-> c . Bcz transpose matrix me rows and column reverse ho jayenge
        for (int j = 0; j < n; j++) {
            printf("%d ", arr[i][j]);
        }
        printf("\n");
    }


    return 0;
}