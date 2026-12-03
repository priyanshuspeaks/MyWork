// QUE - Write a program to copy the content of one array into the another in the reverse order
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

    int arrRev[n];
    for(int i=0; i<n; i++){
        arrRev[i] = arr[n-1-i];
        printf("%d ",arrRev[i]);
    }
    return 0;
}