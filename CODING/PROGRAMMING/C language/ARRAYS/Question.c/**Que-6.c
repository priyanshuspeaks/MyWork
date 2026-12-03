// count the number of triplets whose sum is equal to the given value x.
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
        for(int k=j+1; k<n; k++)
            if(arr[j] + arr[i] + arr[k] == x){
                count++;

            printf("(%d,%d,%d)\n",arr[i],arr[j],arr[k]);
            }
       }
    }
    printf("Number of pairs whose sum is equal to x is : %d ",count);
    return 0;
}