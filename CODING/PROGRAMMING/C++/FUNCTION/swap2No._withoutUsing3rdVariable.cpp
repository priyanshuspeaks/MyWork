#include<iostream>
using namespace std;
int main(){

    int a,b;
    cout << "Enter 1st number : ";
    cin >> a;
    cout << "Enter 2nd number : ";
    cin >> b;

    // Swapping without using 3rd variable
    a = a + b; // a = 5+10 = 15
    b = a - b; // b = 15-10 = 5
    a = a - b; // a = 15-5 = 10

    cout << "After swapping : " << endl;
    cout << "a : " << a << endl;
    cout << "b : " << b << endl;
}