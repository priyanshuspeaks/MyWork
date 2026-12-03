#include<iostream>
using namespace std;
int main(){
    int n = 5;
    char ch ='p';
    float f = 5.01;
    cout << sizeof(int) << endl; // or sizeof(n);
    cout << sizeof(long long) << endl;
    cout << sizeof(char) << endl;
    cout << sizeof(float) << endl;
    cout << sizeof(double) << endl;

    // Address :
    cout << &n << endl;
    cout << (void*)&ch << endl; // (void*)&ch means: “Don’t treat this as a char string, just give me the raw pointer value (address).”
    // ⭐️ Note : For most pointers (int*, float*, double*), it prints the address.
	//  •	  But for char*, it behaves differently: it prints the characters at that memory until it sees '\0'.
    // 👉 Why?
    //    Because in C/C++, a string is nothing more than a char* (pointer to characters).
    //     So the library designers made cout treat char* as text by default.
    // ✅ One-liner truth: cout prints addresses for all pointers except char*, because in C++ char* is historically treated as a “string.”
    cout << &f << endl;
    
}