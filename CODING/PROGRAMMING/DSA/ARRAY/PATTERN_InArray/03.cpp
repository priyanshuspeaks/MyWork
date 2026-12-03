// Array - 3 13 12 11 8

// 8 11 12 13 3
// 8 11 12 13 3
// 8 11 12 13 3
// 8 11 12 13 3
// 8 11 12 13 3

#include<iostream>
using namespace std;
int main(){
    int n;
    cout << "Enter size of array : ";
    cin >> n;

    int arr[n];
    for(int i=0; i<n; i++){
        cin >> arr[i];
        }
    for(int i=0; i<n; i++){
        for(int j=n-1; j>=0; j--){
            cout << arr[j] << " ";
        }
        cout << endl;
    }
}