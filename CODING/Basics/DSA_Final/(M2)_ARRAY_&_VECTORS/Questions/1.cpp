// Rotate an array by k position
#include<iostream>
#include<vector>
#include<algorithm>
using namespace std;

void reverse(vector<int>&nums, int start, int end){
    while(start<end){
        swap(nums[start],nums[end]);
        start++;
        end--;
    }
}

int main(){
    vector<int>v;
    int n;
    cout << "Enter size of array: ";
    cin >> n;

    cout << "Enter elemnts in array: ";
    for(int i=0; i<n; i++){
        int val;
        cin >> val;
        v.push_back(val);
    }

    cout << "Enter kth position which you want to rotate array: ";
    int k;
    cin >> k;

    k = k%n; // To avoid index out of Boundary and cancel all complete rotation.
    if(k==0 || k==n) return 0; // no need to reverse

    n = v.size();

    reverse(v,0,n-1);
    reverse(v,k,n-1);
    reverse(v,0,k-1);

    for(int i=0; i<n; i++){
        cout << v[i] << " ";
    }

}