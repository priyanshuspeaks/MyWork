// Note: Double pointer is used to store the address of a single pointer.
// Triple pointer stores the address of a double pointer.

#include<iostream>
using namespace std;

int main() {
    int n = 17;              // Let's say address of n is 0x61ff0c
    int* ptr1 = &n;          // ptr1 stores 0x61ff0c
    cout << n << endl;       // Output: 17
    cout << &n << endl;      // Output: 0x61ff0c

    // Single pointer
    cout << ptr1 << endl;    // Output: 0x61ff0c (same as &n)
    cout << *ptr1 << endl;   // Output: 17 (value at address stored in ptr1)

    // Double pointer
    int** ptr2 = &ptr1;      // Let's say address of ptr1 is 0x61ff08
    cout << ptr2 << endl;    // Output: 0x61ff08 (address of ptr1)
    cout << *ptr2 << endl;   // Output: 0x61ff0c (value stored in ptr1 → address of n)
    cout << **ptr2 << endl;  // Output: 17 (value at address stored in ptr1) . Double times pointing

    // Triple pointer
    int*** ptr3 = &ptr2;     // Let's say address of ptr2 is 0x61ff04
    cout << ptr3 << endl;    // Output: 0x61ff04 (address of ptr2)
    cout << *ptr3 << endl;   // Output: 0x61ff08 (value stored in ptr3 → address of ptr1)
    cout << **ptr3 << endl;  // Output: 0x61ff0c (value stored in ptr1 → address of n)
    cout << ***ptr3 << endl; // Output: 17 (value of n)

    return 0;
}