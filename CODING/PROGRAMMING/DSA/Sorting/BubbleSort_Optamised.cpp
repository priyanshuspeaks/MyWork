// optamised bubble sort can achieve best case time complexity from O(n²) ➔ O(n) when the array is already sorted!
// if array is completely unsorted than time complexity still be O(n²)
#include<iostream>
using namespace std;
// 5,8,3,1,9,2
void swap(int* a, int* b){
    int temp = *a;
    *a = *b;
    *b = temp;
    return;
}
void sort(int n, int arr[]){
    bool swapping = false;
    for(int i=0; i<n-1; i++){
        for(int j=0; j<n-1-i; j++){
            if(arr[j]>arr[j+1]){
                swap(&arr[j],&arr[j+1]);
                swapping = true;
            }
        }
        if(swapping==false) break;
    }
}
int main(){
    int n;
    cout << "Enter size of array : ";
    cin >> n;
    int arr[n];
    cout << "enter elements : ";
    for(int i=0; i<n; i++){
        cin >> arr[i];
    }

    for(int i=0; i<n; i++){
        cout << arr[i] << " ";
    }
    cout << endl;
    // ⭐️LOGIC
    //  After first complete loop (i=0), the largest element reaches the last position.
    // In each itration of i, we are using j for travelling in array from left to right so that we place the largest element to the right most side
	// •Then next largest in next pass(i.e i=1) and so on.
    
    sort(n,arr);

    cout << "Sorted array : " << endl;
    for(int i=0; i<n; i++){
        cout << arr[i] << " ";
    }
}

// 👉 Normal Bubble Sort:
// Always runs n-1 passes, even if the array gets sorted earlier.

// 👉 Optimized Bubble Sort:
// If during any pass no swaps happen, it means the array is already sorted,
// so you can stop early — no need for extra passes.

// If the array becomes sorted earlier, no need to continue unnecessary passes!
// This improves best case time complexity from O(n²) ➔ O(n) when the array is already sorted!