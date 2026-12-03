#include<iostream>
using namespace std;
void change(vector<int>x){
    x.at(0) = 100; // value at an index changed here
    cout << endl << "vector in the change function: " << endl;
    for(int i=0; i<x.size(); i++){
        cout << x.at(i) << " ";
    }
}
int main(){
    vector<int>v;
    // ⭐️⭐️Vectors are pass by value. Each time you pass it into function, new vector is created which is copy of the orginal vector.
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
    } // but changed value doesn't reflect in the original vector that is passed.
    // Hence it is pass by value..

}