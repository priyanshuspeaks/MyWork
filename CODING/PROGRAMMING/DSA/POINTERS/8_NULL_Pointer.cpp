#include<iostream>
using namespace std;
int main(){
    int* ptr1; // will store any garbade address - Variable address (address change every time which we dont want);
    cout << ptr1 << endl;
    // so we use NULL pointer
    int* ptr = NULL; //  Reserved address (constant)
    cout << ptr << endl; //0x0
    // int * ptr = 0  or  int* ptr ='\0' all 3 are same i.e 0x0
}