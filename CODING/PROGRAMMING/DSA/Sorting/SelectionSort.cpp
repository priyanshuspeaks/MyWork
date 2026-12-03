// Selection sort is always O(n²) even if array is sorted.(reason think or look bottom most)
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
   for(int i=0; i<n; i++){
    int min=INT_MAX;
    int indx=i;
    for(int j=i+1; j<n; j++){
        if(arr[j]<min){
            min = arr[j];
            indx = j;
        }
        }
        swap(&arr[i],&arr[indx]);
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
    // Selection Sort - Concept: Jo unsorted array h usme min element dhundo aur uske INDEX ko unsorted array k 1st element se swap krdo
    // Here we are trying to find minimum element ka Index so that usko arr[i] <-> arr[indx] swap kr ske
    
    sort(n,arr);

    cout << "Sorted array : " << endl;
    for(int i=0; i<n; i++){
        cout << arr[i] << " ";
    }
}

// 🧠 Tiny note (for deep learning):
// 	•	Selection sort is always O(n²) even if array is sorted.
// 	•	There’s no “early break” like Bubble Sort (because finding minimum needs full scan).
// 	•	So this current version cannot be made faster unless you change the algorithm itself (not selection sort anymore).