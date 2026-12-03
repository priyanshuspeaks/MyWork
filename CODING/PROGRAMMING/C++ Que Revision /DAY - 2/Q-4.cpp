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
    int count =0, search;
    cout << "Enter an element to search : ";
    cin >> search;

    for(int i=0; i<n; i++){
        if(arr[i]==search) count ++;
    }
    cout << "Element " << search << " present " << count << " times in the array";
    
}