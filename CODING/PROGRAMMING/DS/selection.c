#include<stdio.h>
#include<limits.h>
int main(){
    int n = 5;
    int arr[] = {5,4,2,3,1};

    for(int i=0; i<n-1; i++){
        int min = INT_MAX;
        int index = 0;
        for(int j=i; j<n; j++){
            if(arr[j]<min){
                min = arr[j];
                index = j;
            }
        }
            int temp = arr[i];
            arr[i] = arr[index];
            arr[index] = temp;
    }

    for(int i=0; i<n; i++){
        printf("%d ",arr[i]);
    }
}