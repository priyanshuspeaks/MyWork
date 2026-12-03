// Given an integer n. create an array containing squares of all natural numbers till n and print the array.
#include<iostream>
using namespace std;
int main(){

    int n;
    cout << "Enter size of array : ";
    cin >> n;
    int arr[n];
    
    for(int i=0; i<n; i++){
        arr[i] = (i+1)*(i+1);
    }
    cout << "Array containg sq of natural numbers is : " << endl;
    for(int i=0; i<n; i++){
        cout << arr[i] << " "; 
    }
}