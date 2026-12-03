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
    int search = 0;
    cout << "Enter searching element : ";
    cin >> search;

    for(int i=0; i<n; i++){
        if(arr[i]==search){
            cout << "Element " << search << " found at index " << i ;
            return 0;
        }
    }
    cout << "Element " << search << " not found";
    
}