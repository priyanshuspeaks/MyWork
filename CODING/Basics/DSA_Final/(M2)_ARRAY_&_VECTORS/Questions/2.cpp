// Sort 0's and 1's in the array
// eg: 0 1 0 1 1 0 1 0 0 1 -> 0 0 0 0 0 1 1 1 1 1

#include<iostream>
#include<vector>
#include<algorithm>
using namespace std;
int main(){
    vector<int>v;
    int n;
    cout << "Enter size of array: ";
    cin >> n;

    cout << "Enter 0s and 1s in array: ";
    for(int i=0; i<n; i++){
        int val;
        cin >> val;
        if(val!=0 && val!=1){
            cout << "Invalid Input";
            return 0;
        }
        v.push_back(val);
    }

// 👉M#1: using two pointer (done myself)
    // Two pointer means two variable which points to particular memory locations..
    int i=0;
    int j=0;
    while(j<v.size()){
        if(v[j]==0){
            swap(v[i],v[j]);
            i++;
        }
        j++;
    }

    // for (int j = 0; j < n; j++) {
    // if (v[j] == 0) {
    //     swap(v[i], v[j]);
    //     i++;
    //     }
    // }

// // 👉M#2: Using zero and ones's count (by sir)
//     int count0 = 0;
//     int count1 = 0; // or use: count1 = n - count0; directy without declaring count1
//     for(int i=0; i<v.size(); i++){
//         if(v[i]==0) count0++;
//         else count1++;
//     }
//     for(int i=0; i<v.size(); i++){
//         if(i<count0) v[i] =0;
//         else v[i] = 1;
//     }

    // print
    for(int i=0; i<v.size(); i++){
        cout << v[i] << " ";
    }
}