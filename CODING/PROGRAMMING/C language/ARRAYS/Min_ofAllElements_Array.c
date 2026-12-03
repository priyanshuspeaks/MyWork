#include<stdio.h>

int main(){
    int n;
    printf("Enter length pf Array : ");
    scanf("%d",&n);

    int arr[n];

    for(int i=0; i<n; i++){
        printf("Enter element number %d : ",i+1);
        scanf("%d",&arr[i]);
    }
    int min = arr[0];

    for(int i=0; i<n; i++){
        if(min > arr[i])
            min = arr[i];
    }
    printf("The minimum Element is : %d",min);
    return 0;
}