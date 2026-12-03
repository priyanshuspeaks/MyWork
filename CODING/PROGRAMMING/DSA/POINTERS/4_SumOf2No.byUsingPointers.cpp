// write a program to calculate sum of two numbers using pointers
#include<iostream>
using namespace std;
int main(){
// M#1 :
    // int a,b;
    // cout << "Enter 1st No. : ";
    // cin >> a;
    // cout << "Enter 2nd No. : ";
    // cin >> b;
    // int* p1 = &a;
    // int* p2 = &b;
    // cout << "Sum is : " << *p1 + *p2;

// ⭐️ M#2 :
    int a,b;
    int* p1 = &a; // dabba ban chuka h to address already ban chuki hogi
    int* p2 = &b;
    cout << "Enter 1st No. : ";
    cin >> *p1; // so we can take input by using pointer as well
    cout << "Enter 2nd No. : ";
    cin >> *p2;
    cout << "Sum is : " << *p1 + *p2;
}