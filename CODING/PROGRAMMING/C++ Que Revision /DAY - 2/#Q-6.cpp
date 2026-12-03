#include<iostream>
using namespace std;
int main(){
    int n;
    cout << "Enter size of an array : ";
    cin >> n;
    int arr[n];
    cout << "Enter elements in array : ";
    for(int i=0; i<n; i++){
        cin >> arr[i];
    }
    int max = INT_MIN, max2 = INT_MIN;
    for(int i=0; i<n; i++){
        if(max < arr[i]) max = arr[i];
    }
    for(int i=0; i<n; i++){
        if(max2 < arr[i] && arr[i]!=max) max2 = arr[i];
    }
    if(max2==INT_MIN) cout << "All elements are same, no 2nd largest element";
    else  cout << "2nd max element in array is " << max2;
}