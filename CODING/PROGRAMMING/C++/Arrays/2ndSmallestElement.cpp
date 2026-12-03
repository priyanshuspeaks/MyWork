#include<iostream>
using namespace std;
int main(){
    int arr[] = {2,4,6,8,10,3,5,7,9};
    int n = sizeof(arr)/4;
    int mn = INT_MAX;

    for(int i=0; i<n; i++){
        mn = min(mn,arr[i]);
    }

    int smin = INT_MAX;
    for(int i=0; i<n; i++){
        if(arr[i]!=mn) smin = min(smin,arr[i]);
    }
    cout << "2nd min element in array is : " << smin;
}