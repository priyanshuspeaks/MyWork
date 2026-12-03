// Trapping rain problem

// Non-optimised method (TC-O(n^2), SC-O(1))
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

// array k end elemnts m water store ho he nhi skta kyuki rokne wla kuch h he nhi so water always zero at v[0] and v[n-1]
// Kise bhe index pe water tbhi store hoga agar uske left side and right side ke khi bhe uss index k height se bara wall hoga tbhi to he uss particular index pe water reh payega. So if left_hmax or right_hmax any one is <= v[i] to water zero hoga
// water ek index pe hoga: min(left_hmax, right_hmax) - v[i] bcoz : water left and right hmax m uss side se beh jayega jo chota h so chota hmax metter krega water hold krne k liye and v[i] subtracted bcoz jo array ek index pe phyle se block h wo water ka space le rakha so usse hatayenge tbhi uss index pe kitna water h pta chlega
