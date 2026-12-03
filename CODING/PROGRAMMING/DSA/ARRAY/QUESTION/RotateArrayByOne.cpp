#include<iostream>
using namespace std;
// 5,8,3,1,9,2

int main(){
    int n;
    cout << "Enter size of array : ";
    cin >> n;
    int arr[n];
    cout << "enter elements : ";
    for(int i=0; i<n; i++){
        cin >> arr[i];
    }
    // M#2 :
    // int prev = arr[n-1];
    // for(int i=0; i<n; i++){
    //     int store = arr[i];
    //     arr[i] = prev;
    //     prev = store;

    // }
    
// 👉M#1 : Best
    int store = arr[n-1];
    for(int i=n-1; i>0; i--){
        arr[i]= arr[i-1];
    }
    arr[0] = store;

    cout << "Req array is : " << endl;
    for(int i=0; i<n; i++){
        cout << arr[i] << " ";
    }
}
