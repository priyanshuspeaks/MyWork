// Rotate the given array by 'K' steps.

#include<stdio.h>
void reverse(int arr[], int a, int b){
    for(int i=a,j=b; i<=j; i++, j--){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
int main(){
    int n;
    printf("Enter the lenghth of arrray : ");
    scanf("%d",&n);

    int arr[n];
    for(int i=0; i<n; i++){
        printf("Enter element number %d : ",i+1);
        scanf("%d",&arr[i]);
    }
    
    int k;
    printf("Enter number of step by reverse the array : ");
    scanf("%d",&k);

    if(k>n) k = k%n; // Step-0 - for k>n humm uska remainder nikal kr k in multiple of n ko cut kr rhe h

    reverse(arr,0,n-1); // Step 1-Reversing the complete array
    reverse(arr,0,k-1); // Step 2- Reversing a part of array from start to k(step) number of elements
    reverse(arr,k,n-1); // step 3- reversing the remaining elements jo k ke aage baach gye h till last to get the required aerray.

    for(int i=0; i<n; i++) printf("%d ",arr[i]); // print the required array
    return 0;
}