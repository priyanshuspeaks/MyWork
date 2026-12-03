// Que- Given an array of integers, move all the zeros present in the array to the end while maintaining the relative order of the non-zero elements. (The order of all other elements should be same.)

#include<stdio.h>
int main(){
    int n;
    printf("Enter the size of the array: ");
    scanf("%d",&n);

    int arr[n];
    // int arr[] = {5,0,2,0,0,4,1,3,0,7};
    printf("Enter the elements of the array: ");
    for(int i=0;i<n;i++){
        scanf("%d",&arr[i]);
    }
    int index_count=0;
    int brr[n];
    // // Move all non-zero elements to the front of brr -  Firstly Non-zero elements if se dhundh kr new array m serially dalla.(zero wale ko skip kr diya & and ek index bhe maintain kiya hua so that baad m zero wale elemnts ko kis index ke baad bharna h last tak)
    for(int i=0; i<n; i++){
            if(arr[i] !=0){
                brr[index_count] = arr[i];
                index_count++;
        }
    }
    // // Fill the remaining positions in brr with zeros - Now, all the elements from the index_count are zero so fill them with zero.
    for(int i=index_count; i<n; i++){
        brr[i] = 0;
    }
    printf("The array after moving all zeros to the end is : ");
    for(int i=0; i<n; i++){
        printf("%d ",brr[i]);
    }
    return 0;
}
// Time complexity : O(n) - as we are using only one loop.
// Space complexity : O(n) - as we are using extra space for new array.
