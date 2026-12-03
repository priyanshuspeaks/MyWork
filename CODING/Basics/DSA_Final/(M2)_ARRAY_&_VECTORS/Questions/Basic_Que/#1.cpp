// Find last occurance of x in the vector
#include<iostream>
#include <vector>
using namespace std;
int main(){
    int n;
    cout << "Enter number of elements in vector: ";
    cin >> n;

    vector<int>v;

    cout << "Enter elemnts in vector: ";
    for(int i=0; i<n; i++){
        int value;
        cin >> value;
        v.push_back(value);
    } 

    cout << "Enter occurance elemnt to find: ";
    int x;
    cin >> x;

    int index;
    bool found = false;

    for(int i = n-1; i>=0; i--){ // i = (int)v.size() - 1; or i = n-1.  never use i = v.size()-1; bcoz -:
        // 🌟🌟 New Concept: ye jo v.size()-1 h na isme v.size() unsigned no. h (Rule 1 - In an expression, if one operand is unsigned,the entire expression is converted to unsigned.)
        // Rule 2 - Unsigned integers live on a circle, not a number line. So a 4 bit unsigned integer : 0->15 hoga, so 0-1 jaise hoga mtlb 15 hogya (This is known as wrap around). So yha es loop m initial value 8 byte ka max number initialised ho jayega and create big problem.
        // so either do type convesion to int or use 'n' in place of v.size() there.
        if(v.at(i)==x) {
            index = i;
            found = true;
            break;
       }
    }

    if(found) cout << "Elemnt occured at index " << index;
    else cout << "not found";

}