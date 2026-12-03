#include<stdio.h>
int main(){
    int n = 5;
    int arr[] = {5,4,3,2,1};

    for(int i=0; i<n; i++){
        for(int j=i; j>0; j--){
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
}