#include<iostream>
using namespace std;
int main(){
    int n;
    cout << "Enter size of array : ";
    cin >> n;
    int arr[n];
    cout << "Enter elements in array : ";
    for(int i=0; i<n; i++){
        cin >> arr[i];
    }
    // Reversing using two-pointer technique
    int start = 0, end = n - 1;
    while(start < end) {
        int temp = arr[start];
        arr[start] = arr[end];
        arr[end] = temp;
        start++;
        end--;
    }

//M#2 : 
    // for(int i=0; i<n/2; i++){
    //    int temp = arr[i];
    //     arr[i] = arr[n-1-i];
    //     arr[n-1-i] = temp;
    // }
    cout << "Array in reverse order : " << endl;
    for(int i=0; i<n; i++){
        cout << arr[i] << " ";
    }
}