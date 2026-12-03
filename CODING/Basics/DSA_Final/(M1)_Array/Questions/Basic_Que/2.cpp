// Linear Search
#include<iostream>
using namespace std;
int main(){
    int size;
    cout << "Enter size of array ";
    cin >> size;
    int arr[size];
    cout << "Enter elements in array: ";
    for(int i=0; i<size; i++){
        cin >> arr[i];
    }
    int search;
    cout << "Enter elemnt to search : ";
    cin >> search;

    for(int i=0; i<size; i++){
        if(arr[i]==search){
            cout << "element found";
            return 0;
        }
    }
    cout << "Element not found";
}