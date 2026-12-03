#include<iostream>
#include<vector>
#include<algorithm>
using namespace std;

int left_hmax(vector<int>&v, int indx){
    int n=v.size();
    int max = INT_MIN;
    for(int i=indx-1; i>=0; i--){
        if(v[i]>max) max=v[i];
    }
    if(max==INT_MIN) return 0;
    else return max;
}

int right_hmax(vector<int>&v, int indx){
    int n=v.size();
    int max = INT_MIN;
    for(int i=indx+1; i<n; i++){
        if(v[i]>max) max=v[i];
    }
    if(max==INT_MIN) return 0;
    else return max;
}
    
int main(){
    int n;
    vector<int>v;

    cout << "Enter size of array: ";
    cin >> n; 

    cout << "Enter elemnts : ";
    for(int i=0; i<n; i++){
        int val;
        cin >> val;
        v.push_back(val);
    }
    // int left_hmax = 0;
    // int right_hmax =0;
    int water = 0;
    for(int i=0; i<n; i++){
        if(i!=0 && i!=n-1){
            int store = min(left_hmax(v,i),right_hmax(v,i)) - v[i];
            if(store<0) store =0;
            water += store;
        }
    }

    cout << "Water unit is: " << water;

}