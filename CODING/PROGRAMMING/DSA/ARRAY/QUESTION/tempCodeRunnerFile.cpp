// Given an array of size N-1 in which there element from 1 to N but with a missing element inside the array. Find that missing element?
#include<iostream>
using namespace std;
int main(){
    int n;
    cout << "Natural numbers upto : ";
    cin >> n;
 
    int sumOrg = n*(n+1)/2;
    int arrSum =0;
    int arr[n];
    cout << "Enter " << n-1 << " elements in array : ";
    for(int i=0; i<n-1; i++){
        cin >> arr[i];
        arrSum += arr[i];
    }
    cout << "Mising element is : " << sumOrg - arrSum;
}