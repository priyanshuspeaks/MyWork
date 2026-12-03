// to find a non-repeating element in an array.
// All elements appear exactly twice, except one single element.2
//  The cleanest way (if there’s exactly one non-repeating element and all others repeat twice)

#include<iostream>
using namespace std;
int nonrepeat(int n,int arr[]){
    int FullSum =0;
    int sum=0;
    for(int i=0; i<n; i++){
        FullSum += arr[i];
    }
    // cout << FullSum<< endl;
    for(int i=0; i<n-1; i++){
        for(int j=i+1; j<n; j++){
            if(arr[i]==arr[j]){
                sum += 2*arr[i];
            }
        }
    }
    // cout << sum << endl;
    return FullSum - sum;
}
int main(){
    int n;
    cout << "Enter odd size of array : ";
    cin >> n;

    int arr[n];
    for(int i=0; i<n; i++){
        cin >> arr[i];
    }
    cout << nonrepeat(n,arr);
}