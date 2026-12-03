// Vector is a Dynamic array
// when vector size get full than it creates a new array of double size with the same name as arr and copy all elemnts in that new array. And this process will continue..
// Syntax - vector<int>arr; 
// Header file to include - #include<vector>
#include<iostream>
#include<vector>
using namespace std;
int main(){
    vector<int>v;

    // 👉Insert value using push_back✅ and not v[index]❌ as by default v[] is not made to check and increase size of array while inserting elemnt
    v.push_back(25);
    v.push_back(20);
    v.push_back(15);
    v.push_back(10);
    v.push_back(5);
    // what push_back does that it start with zero size array and check if size not available than double it (capacity=1) then insert first elemnt and recheck full? than gain double it (capacity=2) and insert the next elemnt and check again full? double it again (capacity=4)..
    v[5] = 1; // ‼️ It works only when used at last index (not recommended at all) but if done in b/w it will insert a garbage value at the index

    // 👉To access/print or update use v[index]
    v[0] = 100;

    cout << v[0] << " ";
    cout << v[1] << " ";
    cout << v[2] << " ";
    cout << v[3] << " ";
    cout << v[4] << " " << endl;

    // 👉To delete use pop_back();
    v.pop_back(); // delete one elemnt from end

    // 🔥size vs capacity in vector : 
    // size - No. of elemnts currently present in the vector
    // ⭐️ v.size(); To find size
    // capacity - Actual capacity it created during the process of dubling the capacity when it get full. It defines how much memory used by the vector.
    // ⭐️ v.capacity; To find capacity 

    // To print:
    for(int i=0; i<v.size(); i++){
        cout << v[i] << " ";
    }
    cout << endl;

    // 🌟🌟NOTE: After using push_back size auto updated (decreases) but capacity will remains the same (set at max, can increase during push_back but will never reduced)

    // 🌟NOTE: v.at(i) is used to access/print or modify any elemnt at an index. It is exactly same as v[i]

    // ⭐️⭐️ sort(v.begin(),v.end()) to sort the elemnts in vector
    // eg:
    sort(v.begin(),v.end());
    for(int i=0; i<v.size(); i++){
        cout << v.at(i) << " ";
    }

    // ⭐️⭐️ reverse(v.begin(),v.end()) to reverse a vector

}