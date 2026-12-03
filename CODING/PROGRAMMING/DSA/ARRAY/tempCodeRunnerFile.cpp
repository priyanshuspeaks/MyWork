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
    int max = INT_MIN;
    for(int i=0; i<n; i++){
        if(arr[i]>max) max = arr[i];
    }
    int s_max = INT_MIN;
    for(int i=0; i<n; i++){
        if(arr[i]==max) continue;
        if(arr[i]>s_max) s_max = arr[i];
    }
    cout <<s_max;

}