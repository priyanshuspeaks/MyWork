// count the number of elements in given array greater than a given number x.
#include<stdio.h>
int main(){
    int n,x;
    printf("Enter the size of Array : ");
    scanf("%d",&n);
    printf("Enter the number x : ");
    scanf("%d",&x);

    int arr[n];
    for(int i=0; i<n; i++){
        printf("Enter element number %d : ",i+1);
        scanf("%d",&arr[i]);
    }
    int count = 0;
    for(int i=0; i<n; i++){
        if(arr[i]>x) count = count + 1;
    }
    printf("Number of elements greater than x is : %d",count);
    return 0;
}