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
    int mn = arr[0];
    // int mn = INT_MAX;
    
    for(int i=0; i<n; i++){
        // if(arr[i] < mn) mn = arr[i];
        mn = min(mn, arr[i]);
    }
    cout << "Min element is : " << mn;
}