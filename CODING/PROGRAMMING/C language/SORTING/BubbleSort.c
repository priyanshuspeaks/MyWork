// Time complexity of this program of Bubble Sort is O(n^2) and space complexity is O(1):
#include<stdio.h>

int main(){
    int n;
    printf("enter no. of elements : ");
    scanf("%d",&n);
    printf("Enter the elements in array: ");
    int arr[n];
    for(int i=0; i<n; i++){
            scanf("%d",&arr[i]);
    }
    // Bubble Sort - Compare each element with its adjacent element and swap them if they are in the wrong order.
    for(int i=0; i<n-1; i++){ // n-1 bcoz each time completion of a loop ek largest element right m last m jayega, so left most m jo 2nd largest element hoga wo 2nd last m jayega so usse just piche wala auto sort ho jayega na kyuki wo apne aage wala se to chota he hoga                  
        // Note: clearly inner loop is independent of i bcoz hum yha i ka use only number of cycle of array k liye use kr rhe h mtlb kitne number of times loop chlna chaiye jab mera ek bar ek element right most size pe sort ho jata h tab.
        for(int j=0; j<n-1-i; j++){ // 1st loop m jo max element hoga wo sabko swap krte aage jata jayega. Now 2nd loop m 2nd max element hoga wo sabko swap krte aage jayega baas 1st most element se just phyle ruk jayega.And process goes on. So n-1-i se ye m conclude krta hu ke loop m jo mera phichla array ka right most last element tha wo max he hoga.to wrt that prev array each time hume last wale ko compare krne ke koi jarurat nhi. n-1-i mai n-1 bcoz j rakhte he j+1 agle wale ko cover kr lega so uske agle k liye ek extra aage ka j nhi chaiye
            if(arr[j]>arr[j+1]){
                int temp = arr[j];
                arr[j] = arr[j+1];
                arr[j+1] = temp;
            }
        }
    }
    printf("Sorted array is : ");
    for(int i=0; i<n; i++){
        printf("%d ",arr[i]);
    }
    return 0;
}