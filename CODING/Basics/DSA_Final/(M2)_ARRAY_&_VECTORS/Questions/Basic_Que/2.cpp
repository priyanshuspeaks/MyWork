// Two sum - print all possible unique pairs whose sum is equal to target.
#include<iostream>
#include<vector>
using namespace std;
int main(){
    vector<int>v;
    cout << "Enter size of vector: ";
    int n;
    cin >> n;

    cout << "Enter elements in vector: ";
    for(int i=0; i<n; i++){
        int val;
        cin >> val;
        v.push_back(val);
    }

    cout << "Enter target elemnt: ";
    int target;
    cin >> target;

    for(int i=0; i<v.size()-1; i++){
        for(int j=i+1; j<v.size(); j++){
            if(v.at(i)+v.at(j)==target) cout << "(" << i << "," << j << ")" << endl;
        }
    }

}