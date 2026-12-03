#include<iostream>
using namespace std;
int main(){
    int n;
    cout << "Enter size of array : ";
    cin >> n;
    int arr[n];
    cout << "Enter elements in array : ";
    int max = INT_MIN;
    for(int i=0; i<n; i++){
        cin >> arr[i];
        if(max< *(arr+i)) max = *(arr+i);
    }
    cout << "Max elemnet in array is : " << max;

    // Doubts to clear 🌟✨
    // 🙋❓I have one question:
    // int a;
    // int* ptr = &a;
    // here ptr is what - storing address of a or pointing to a (or say pointing to the address of a)
    // The Answer: ptr is STORING the address of a
    // "Pointing" is Just Terminology:
    // When we say "ptr points to a", it's just a way of saying "ptr stores the address of a".
    // These phrases mean the SAME thing:
    // "ptr points to a"
    // "ptr stores the address of a"
    // "ptr contains the address where a is located"

    // 🙋❓you are just adding 1 in arr than how this (Adds 1 × sizeof(int) = 4 bytes) of 4 bytes get added into the address?
    // The Compiler Does This Automatically!
    // When you write arr + 1, the compiler automatically multiplies by sizeof(datatype) behind the scenes.
    // What Does arr + 1 Actually Do?
    // This is NOT regular math addition! This is pointer arithmetic.
    // ⭐️The rule for pointer arithmetic:
    //  pointer + n = pointer + (n × size_of_pointed_type)
    // So when compiler sees:
    // arr + 1  // where arr points to int
    // Compiler translates it to:
    // 2000 + (1 × sizeof(int))
    // 2000 + (1 × 4)
    // 2000 + 4
    // = 2004

    // ❓Why This Rule Exists?
    // The compiler knows:
    // arr is of type int* (pointer to int)
    // Each int occupies 4 bytes in memory
    // To reach the "next int", you need to skip 4 bytes, not 1 byte
    // ⭐️The Magic:
    // Pointer arithmetic is designed so that *(arr + i) always gives you the i-th element correctly, regardless of data type size!
    // This is why *(arr + i) and arr[i] are identical - they both calculate the same address and fetch the same value! 🎯

    // 👉 To verify this concept run the below piece of code.
    /* int main(){
    int a=5;
    int* ptr = &a;
    cout << ptr << endl;
    cout << (ptr+1) << endl;
    cout << (ptr + 2);
    } */

    // 🙋❓ptr is pointer to the address. than what is *ptr, it is also a pointer or we call it anything else
    // What Each One Is:
    // ptr = pointer variable (contains an address)
    // *ptr = regular value (same type as what ptr points to)

    // ⭐️The Key Point:
    // ptr is a pointer
    // *ptr is just a regular int value (not a pointer)

    // When you write *ptr, you're "dereferencing" the pointer - converting from address to the actual value stored at that address.
    // *ptr is the same as writing a directly - they both give you the integer value 10.
    // So *ptr is called the "dereferenced value" or "the value pointed to by ptr" - but it's NOT a pointer itself! 🎯

    // 🙋❓one thing ptr is pointing to the address of the value or just to the value?
    // ptr is pointing to the VALUE, NOT to the "address of the value"

}