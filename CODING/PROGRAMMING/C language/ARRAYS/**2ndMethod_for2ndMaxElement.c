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
    int Smax = INT_MIN;
    for (int i = 0; i < n; i++) {
        if (max < arr[i]){
            Smax = max; // Smax m previous max store kr diya
            max = arr[i]; //max is now new max
        }
        else if(Smax<arr[i] && max!=arr[i]) // else will only run when above if condn does not run that clearly means that max>arr[i]
        Smax=arr[i]; // NOTE: we need to use max!=arr[i] bcoz jab elements same ho jayenge isliye . Eg: 5,5,3,2,1 or 2,4,7,7,5,1
    }
    printf("The maximum element is: %d\n",Smax);
    return 0;
}