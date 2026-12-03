#include<iostream>
using namespace std;

int main() {
    int a, b, c;
    cout << "Enter three numbers: ";
    cin >> a >> b >> c;

    if (a == b && b == c) { 
        cout << "All numbers are equal"; 
    }
    else if (a >= b && a >= c) {
        cout << a << " is the largest number";
    }
    else if (b >= a && b >= c) {
        cout << b << " is the largest number";
    }
    else {
        cout << c << " is the largest number";
    }

    return 0;
}