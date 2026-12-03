// Given a vector of strings of integer in which you have to find the maximum number same as in the string format.
#include<iostream>
#include<vector>
using namespace std;
int main(){
    vector<string>v = {"0123","0023","456","00182","940","02901"};
    // or string arr[] = {"0123","0023","456","00182","940","2901"};

    // ⭐️⭐️NOTE: whenever you convert a string to int or long long, the leading zeros are ignored automatically.
    // eg: '009201' -> 9201

    int max = INT_MIN;
    string store = v[0];
    for(int i=0; i<v.size(); i++){
        if(stoi(v[i])>max){
            max = stoi(v[i]);
            store = v[i];
        }
    }
    cout << "Max number is " << store;
}