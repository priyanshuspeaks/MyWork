// Find the total number of pairs in the Array, whose sum is equal to the given value of X
#include<stdio.h>
int main(){
    int n;
    printf("Enter the size of Array : ");
    scanf("%d",&n);
    int x;
    printf("Enter the value of x : ");
    scanf("%d",&x);
    
    int arr[n];
    for(int i=0; i<n; i++){
        printf("Enter element number %d : ",i+1);
        scanf("%d",&arr[i]);
    }
    int count = 0;
    for(int i=0; i<n; i++){
       for(int j=i+1; j<n; j++){
            if(arr[j] + arr[i] == x){
                count++;

            printf("(%d,%d)\n",arr[i],arr[j]);
            }
            
       }
    }
    printf("Number of pairs whose sum is equal to x is : %d ",count);
    return 0;
}