// Reverse a part of array
#include<iostream>
#include<vector>
#include<algorithm>
using namespace std;
int main(){
    int n;
    vector<int>v;
    cout << "Enter size of array: ";
    cin >> n;

    cout << "Enter elemnts in array: ";
    for(int i=0; i<n; i++){
        int val;
        cin >> val;
        v.push_back(val);
    }

    int start, end;
    cout << "Enter start and end index of array which you want to reverse: ";
    cin >> start >> end;

    int i = start;
    int j = end;
    while(i<=j){
        swap(v[i],v[j]);
        i++;
        j--;
    }

    for(int i=0; i<v.size(); i++){
        cout << v[i] << " ";
    }
}