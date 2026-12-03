#include<iostream>
using namespace std;
int main(){
    // int n;
    // cout << "Enter size of array : ";
    // cin >> n;
    // int arr[n];
    // cout << "Enter elemnts in array : ";

    int arr[] = {1,2,3,4,5,6,7,8,9};
    int n = sizeof(arr)/4;
    int product = 1;
    for(int i=0; i<n; i++){
        product *= arr[i];
    }
    cout << "Product of all elements in array is : " << product;
}