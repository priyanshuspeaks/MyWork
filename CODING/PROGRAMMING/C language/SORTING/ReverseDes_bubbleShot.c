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
        int check = 0; // to check the array is sorted or not
        for(int j=n-1;j>i; j--){ // Note: yha j>i+1 maat sochna bcoz wha >= nhi h > h (for eg: i>0 mtlb i==1)
           if(arr[j]>arr[j-1]){
            int temp = arr[j];
            arr[j] = arr[j-1];
            arr[j-1] = temp;
            check = 1;
           }
        }
        if(check == 0){
            break;
        }
    }
    for(int i=0; i<n; i++){
        printf("%d ",arr[i]);
    }
    return 0;
}