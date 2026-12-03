//Move all -ve numbers to begineening and +ve numbers to end;
// Treating 0 as non-negative
#include<iostream>
#include<vector>
#include<algorithm>
using namespace std;
int main(){
    vector<int>v;
    int n;
    cout << "Enter size of array: ";
    cin >> n;

    cout << "Enter any positive or negative number: ";
    for(int i=0; i<n; i++){
        int val;
        cin >> val;
        v.push_back(val);
    }

    int i=0;
    int j=0;
    while(j<n){
        if(v[j]<0){
            swap(v[i],v[j]);
            i++;
        }
        j++;
    }

    for(int i=0; i<n; i++){
        cout << v[i] << " ";
    }
}
