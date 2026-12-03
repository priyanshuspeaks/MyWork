/*
CONCEPT: Scope Determines Object Lifetime in C++

1) If a variable is declared INSIDE a loop/block:
   - It is created (constructed) every time execution enters the block.
   - It is destroyed when the block ends.
   - A NEW object is created each iteration.

2) If a variable is declared OUTSIDE the loop:
   - It is created once.
   - The SAME object is reused in every iteration.
   - Only its contents change.

This is why in Pascal's Triangle:

for (int i = 0; i < n; i++) {
    vector<int> row(i+1, 1);
}

A NEW 'row' vector is created in every iteration,
because it is declared inside the loop block.
*/

#include <iostream>
#include <vector>
using namespace std;

int main() {

    cout << "Declared INSIDE loop:\n";
    for (int i = 0; i < 2; i++) {
        vector<int> v(3, i);   // New object each iteration
        cout << "Iteration " << i 
             << " | Address: " << &v << endl;
    }

    cout << "\nDeclared OUTSIDE loop:\n";
    vector<int> v;   // Created once
    for (int i = 0; i < 2; i++) {
        v.resize(3, i);   // Same object reused
        cout << "Iteration " << i 
             << " | Address: " << &v << endl;
    }

    return 0;
}