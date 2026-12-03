#include<iostream>
using namespace std;
int main(){
    int arr[] = {2,4,6,8,10,3,5,7,9};
    int n = sizeof(arr)/4;

    int mx = INT_MIN;
    
    for(int i=0; i<n; i++){
        if(arr[i]>mx) mx = arr[i];
        // mx = max(mx,arr[i]);
    }

    int smax = INT_MIN;
    for(int i=0; i<n; i++){
        if(arr[i]!=mx){ // smax m mujhe 2nd max element dalna h so yha ess if condition se mai max element update krne se rok diya hu in smax. so jab max eleement aygea tabhi ye if hit nhi hoga uske alawa wo max element dalega smax m jo ke actually m 2nd max element hoga.(In short smax and arr[i] compare hota rhega & update bhe hota rhega so jab arr[i] agar max hua to compare hone se reject kr diya jayega if condn k dwara so smax m 2nd max element fill ho jayega)
            if(arr[i]>smax) smax = arr[i];
        }
        // if(arr[i]!=mx) smax = (smax,arr[i]);
    }
    cout << "2nd largest element in array is : " << smax;
}