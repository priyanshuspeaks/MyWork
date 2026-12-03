#include<iostream>
#include<vector>
using namespace std;
int main(){
    // 👉Vector with initial size
    vector<int>v(5); // It created initially a vector with size = 5 and capacity = 5
    cout << v.size(); // 5. ✨✨But why not size = 0?? Bcoz vector<int>v not only declare but inialised as well with zero filled at each of the five index.
    cout << v.capacity(); // 5
    
    // 🌟NOTE: In the case of array -:
    int arr[5];
    cout << arr[1]; // ‼️Garbage value (as no value initialised at any index)
    int brr[5] = {2,4};
    cout << brr[3]; // 0 // as at other indices zero already filled while initalizing above.

    // 👉vector with initial size and same elemnt filled at every index
    vector<int>v2(5,7); // size & capacity is 5 with 7 at each index.

    cout << endl;
    // 👉Input (M#1) using v[index] only when you initialised vector with size. (As at every index zero get filed so we are free to use v[index] as an updation)
    for(int i=0; i<v.size(); i++){
        cin >> v[i]; // or v.at(i);
    }

    for(int i=0; i<v.size(); i++){
        cout << v[i] << " "; // or v.at(i);
    }

    // 👉Input (M#2) using push_back(value) only when you know how much input to take (loop to stop) and vector is not initialised with size.
    vector<int>v3;
    for(int i=0; i<5; i++){ // ❌dont use v3.size() here as initial size is 0
        int value;
        cin >> value;
        v3.push_back(value);
    }

    for(int i=0; i<v3.size(); i++){
        cout << v3[i] << " ";
    }

    
}