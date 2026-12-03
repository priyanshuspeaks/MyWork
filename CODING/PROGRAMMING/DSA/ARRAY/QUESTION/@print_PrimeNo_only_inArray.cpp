#include<iostream>
using namespace std;
int prime(int n){
    if(n <= 1) return 0;  // Correctly handle 1 and negatives
    for(int i=2; i*i<=n; i++){
        if(n%i==0){
            return 0; // Not a prime
        }
    }
    return 1;  // Is a prime
}
int main(){
    int n;
    cout << "Enter size of array : ";
    cin >> n;

    int arr[n];
    for(int i=0; i<n; i++){
        cin >> arr[i];
        if(prime(arr[i])==1){
            cout << arr[i] << " ";
        }
    }
    
}