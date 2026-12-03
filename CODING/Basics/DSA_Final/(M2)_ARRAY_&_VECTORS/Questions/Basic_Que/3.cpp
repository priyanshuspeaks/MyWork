// Reverse an array
#include<iostream>
#include<vector>
using namespace std;
void swaping(int &a, int &b){ // (int* a, int* b)
    int temp = a;
    a = b;
    b = temp;
}
int main(){
    vector<int>v;
    cout << "Enter size of array: ";
    int n;
    cin >> n;

    cout << "Enter elements in array: ";
    for(int i=0; i<n; i++){
        int val;
        cin >> val;
        v.push_back(val);
    }

    for(int i=0; i<v.size()/2; i++){
        swaping(v[i],v[v.size()-1-i]); // or ✨just use swap() funcn and include #include <algorithm>
    }

    // 👀Two pointer Method:
    // int i=0;
    // int j=v.size()-1;
    // while(i<=j){
    //     swaping(v[i],v[j]);
    //     i++;
    //     j--;
    // }

    //👀 Same thing using for loop (Multiple condition):
    // for(int i=0, j=v.size()-1; i<=j; i++,j--){
    //     swaping(v[i],v[j]);
    // }

    for(int i=0; i<v.size(); i++){
        cout << v[i] << " ";
    }
     
}