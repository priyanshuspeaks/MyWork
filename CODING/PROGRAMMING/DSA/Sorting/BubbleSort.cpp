// time complexity O(n²)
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
    for(int i=0; i<n-1; i++){
        for(int j=0; j<n-1-i; j++){
            if(arr[j]>arr[j+1]){
                swap(&arr[j],&arr[j+1]);
            }
        }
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
