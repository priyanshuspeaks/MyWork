#include<iostream>
using namespace std;
int main(){
    int n;
    cin >> n;
    int arr[n];
    cout << "Enter elements in array : ";
    for(int i=0; i<n; i++){
        cin >> arr[i];
    }
    int small = INT_MAX;
    int large = INT_MIN;

    for(int i=0; i<n; i++){
        if(small>arr[i]) small = arr[i];
        if(large<arr[i]) large = arr[i];
    }
    cout << "smallest element in array is " << small;
    cout << endl;
    cout<< "Largest element in array is " << large;


}