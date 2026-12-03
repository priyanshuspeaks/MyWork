#include<stdio.h>
    int main(){
        int arr[8] = {3,7,9,4,1,2,19,16};
        int target;
        printf("Enter the target element : ");
        scanf("%d",&target);
        for(int i=0; i<8; i++){
            for(int j=i; j<8; j++){
                if(arr[i] + arr[j] == target){
                    printf("\n");
                    printf("Two numbers whose sum is the target element are :");
                    printf("%d ",arr[i]);
                    printf("%d",arr[j]);
                }
            }
            
        }
        return 0;
    }