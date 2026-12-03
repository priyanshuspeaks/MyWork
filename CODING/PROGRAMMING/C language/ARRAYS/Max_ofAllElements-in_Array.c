#include<stdio.h>
int main(){
    int n;
    printf("Enter size of Array: ");
    scanf("%d", &n);
    int arr[n];

    for (int i = 0; i < n; i++) {
        printf("Enter element number %d : ", i + 1);
        scanf("%d", &arr[i]);
    }

    int max = arr[0]; // Initialize max to the first element

    // NOTE: by #include<limits.h> you can use INT_MIN that is lowest value of integer that can be stored in computer for integer datatype.That is :
    // #include<limits.h>
    // int max = INT_MIN
    
    for (int i = 0; i < n; i++) {
        if (max < arr[i]) 
        max = arr[i]; // agar max se bara koi mile to usko arr[i] m dal diyo.
    }

    printf("The maximum element is: %d\n", max);
    return 0;
}