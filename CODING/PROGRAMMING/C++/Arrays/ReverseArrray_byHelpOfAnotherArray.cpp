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
    int brr[n];

    for(int i=0; i<n; i++){
        brr[i] = arr[n-1-i];
    }
    cout << "Array in reverse order : " << endl;
    for(int i=0; i<n; i++){
        cout << brr[i] << " ";
    }
}