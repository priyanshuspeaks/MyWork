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
    cout << (void*)&ch << endl;
    cout << &f << endl;
    
}