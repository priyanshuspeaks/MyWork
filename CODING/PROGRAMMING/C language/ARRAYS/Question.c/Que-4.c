// Find the difference between the sum of elements at even indices to the sum of elements at odd indices.
#include<stdio.h>
int main(){
    int n;
    printf("Enter the size of Array : ");
    scanf("%d",&n);
    
    int arr[n];
    for(int i=0; i<n; i++){
        printf("Enter element number %d : ",i+1);
        scanf("%d",&arr[i]);
    }
    int sumEven = 0, sumOdd =0;
    for(int i=0; i<n; i++){
        if(i%2==0) sumEven += arr[i];
        else sumOdd += arr[i];
    }
    printf("Difference is : %d ",sumEven - sumOdd);
    return 0;
}