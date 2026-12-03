#include<stdio.h>
#include<limits.h>
int main(){
    int n;
    printf("Enter size of Array: ");
    scanf("%d", &n);
    int arr[n];

    for (int i = 0; i < n; i++) {
        printf("Enter element number %d : ", i + 1);
        scanf("%d", &arr[i]);
    }

    int max = INT_MIN; // here can use arr[0];
    for (int i = 0; i < n; i++) {
        if (max < arr[i]) 
        max = arr[i];
    }
    int Smax = INT_MIN; // we can not use arr[0]. bcoz if arr[0] will be the largest element than we were unable to find 2nd max element bcoz in that case max element will gonna be printed.
    for (int i = 0; i < n; i++) {
        if(Smax < arr[i] && arr[i]!= max) 
            Smax = arr[i];
    }


    printf("The maximum element is: %d\n",Smax);
    return 0;
}