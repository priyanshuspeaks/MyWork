#include<iostream>
using namespace std;
void change(vector<int>&x){
    x.at(0) = 100; // value at an index changed here
    cout << endl << "vector in the change function: " << endl;
    for(int i=0; i<x.size(); i++){
        cout << x.at(i) << " ";
    }

}
int main(){
    vector<int>v;
    // ⭐️⭐️ We can make vector Pass By Reference using & , eg: in the change function - change(vector<int>&x);
    v.push_back(2);
    v.push_back(4);
    v.push_back(6);
    v.push_back(8);

    cout << "Vector before any change: " << endl;

    for(int i=0; i<v.size(); i++){
        cout << v.at(i) << " ";
    }

    change(v);

    cout << endl << "Vector after change: " << endl;

    for(int i=0; i<v.size(); i++){
        cout << v.at(i) << " ";
    }  // It changed in the orginal vector, Hence Pass by Reference..
    

}