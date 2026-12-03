// This code only works if the same duplicate is always found consecutively.
#include<iostream>
using namespace std;
int main(){
    int n;
    cout << "Enter size of array : ";
    cin >> n;

    int arr[n];
    for(int i=0; i<n; i++){
        cin >> arr[i];
    }
    int check =0; // just to check if it is equal to previous or not
    int previous =INT_MIN; // if a duplicate element is printed one time it will stoire that element and if next time same element appears it will reject to print it.
    for(int i=0; i<n; i++){
        for(int j=i+1; j<n; j++){
            check = arr[i];
            if(arr[i]==arr[j]){
                if(check==previous);
                else {
                    cout << arr[i] << " ";
                previous = arr[j];
                }
            }
        }
    }
}