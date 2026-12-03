//Que- Given an array of integers numbers that is already sorted in non-dec order,find two numbers such that add up to a specific target number.
// (Find first pair only)

#include<stdio.h>
int main(){
    int arr[8] = {1,2,3,4,5,8,9,10};
    int target;
    printf("Enter the target element : ");
    scanf("%d",&target);
    int i=0;
    int j=7;
    while(i<j){
        if(arr[i] + arr[j] == target){
            printf("\n");
            printf("Two numbers whose sum is the target element are :");
            printf("%d ",arr[i]);
            printf("%d",arr[j]);
            break;
        }
        else if (arr[i] + arr[j] > target){ // bcoz j-- chota element do layega 
            j--;
        }
        else { // bcoz i++ bada element do layega
            i++;
        }
        
    }
    return 0;
}