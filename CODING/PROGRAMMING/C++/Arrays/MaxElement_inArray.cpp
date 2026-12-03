#include<iostream>
using namespace std;
int main(){
    int n;
    cout << "Enter size of array : ";
    cin >> n;
    int arr[n];
    cout << "Enter elemnts in array : ";
    for(int i=0; i<n; i++){
        cin >> arr[i];
    }
    int mx = arr[0];
    // int mx = INT_MIN;
    for(int i=0; i<n; i++){
        // if(mx < arr[i]) mx = arr[i];
        mx = max(mx, arr[i]);
    }
    cout << "Max element is : " << mx;
}