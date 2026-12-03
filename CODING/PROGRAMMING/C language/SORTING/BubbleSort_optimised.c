#include<stdio.h>
#include<stdbool.h>
int main(){
    int n;
    printf("enter no. of elements : ");
    scanf("%d",&n);
    printf("Enter the elements in array: ");
    int arr[n];
    for(int i=0; i<n; i++){
            scanf("%d",&arr[i]);
    }

    for(int i=0; i<n-1; i++){ // n-1 bcoz each time completion of a loop ek largest element right m last m jayega, so left most m jo 2nd largest element hoga wo 2nd last m jayega so usse just piche wala auto sort ho jayega na kyuki wo apne aage wala se to chota he hoga
        bool flag = true; // "true means i assume means array is not sorted"   -  flag isliye liya h taki agar koi bhi element swap ho jaye to flag true ho jaye aur agar koi bhi element swap nhi hua to flag false rahega aur hume ye pta chalega ke array is sorted ho chuka h
        // Note: clearly inner loop is independent of i bcoz hum yha i ka use only number of cycle of array k liye use kr rhe h mtlb kitne number of times loop chlna chaiye jab mera ek bar ek element right most size pe sort ho jata h tab.
        for(int j=0; j<n-1-i; j++){ // 1st loop m jo max element hoga wo sabko swap krte aage jata jayega. Now 2nd loop m 2nd max element hoga wo sabko swap krte aage jayega baas 1st most element se just phyle ruk jayega.And process goes on. So n-1-i se ye m conclude krta hu ke loop m jo mera phichla array ka right most last element tha wo max he hoga.to wrt that prev array each time hume last wale ko compare krne ke koi jarurat nhi. n-1-i mai n-1 bcoz j rakhte he j+1 agle wale ko cover kr lega so uske agle k liye ek extra aage ka j nhi chaiye
            if(arr[j]>arr[j+1]){
                int temp = arr[j];
                arr[j] = arr[j+1];
                arr[j+1] = temp;
                flag = false; // agaer ye if chal gya to clearly array sort nhi hui h
            }
            }
            if(flag == true){ // yes, my suumption was right! array is sorted
                break;
        }
    }
    printf("Sorted array is : ");
    for(int i=0; i<n; i++){
        printf("%d ",arr[i]);
    }
    return 0;
}

// ⭐️**NOTE: Dekho loop to ek baarb extra chlega to find ke array sort ho gya h ke nhi. 
// so agar already shorted array h to bhi ek bar loop chalega to find ke array sort h ke nhi.So for that best case time complexity is O(n) and worst case time complexity is O(n^2) and space complexity is O(1) bcoz we are not using any extra space.

// ⭐️⭐️Time Complexity:
// Best Case: O(n) when array is already sorted
// Worst Case: O(n^2) when array is reverse sorted
// Average Case: O(n^2) when array is randomly sorted

// ⭐️⭐️Space Complexity: O(1) for all cases bcoz we are not using any extra space.