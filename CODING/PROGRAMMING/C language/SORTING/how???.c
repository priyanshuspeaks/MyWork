//  This is printing array in inc order mtlb sort ho rha h (Bubble sort)
// Debug it please?

#include<stdio.h>
int main(){
    int n;
    printf("Enter the number of elements in the array: ");
    scanf("%d",&n);
    int arr[n];
    printf("Enter the elements in the array: ");
    for(int i=0; i<n; i++){
        scanf("%d",&arr[i]);
    }
    for(int i=0; i<n-1; i++){
        for(int j=n-1;j>i; j--){
           if(arr[j]<arr[j-1]){
            int temp = arr[j];
            arr[j] = arr[j-1];
            arr[j-1] = temp;
           }
        }
    }
    for(int i=0; i<n; i++){
        printf("%d ",arr[i]);
    }
    return 0;
}