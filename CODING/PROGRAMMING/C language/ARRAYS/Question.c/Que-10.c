// input an array and a number X. Find out if X lies in the array or not, if yes then print its index.

#include<stdio.h>
int main(){
    int n;
    printf("Enter the length of arrray : ");
    scanf("%d",&n);

    int arr[n];
    for(int i=0; i<n; i++){
        printf("Enter element number %d : ",i+1);
        scanf("%d",&arr[i]);
    }
    
    int x;
    printf("Enter your searching number in the array : ");
    scanf("%d",&x);

    for(int i=0; i<n; i++){
        if(arr[i]==x){
            printf("\n%d lies in the array and its index is %d ",x,i+1);
            return 0; // end the code if any match found means as x detected in the array program end
        }
    }
    printf("\nNo %d doesn't match in the array",x); // if no match of x is found than this print no such x found
    return 0;
}