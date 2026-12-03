#include<iostream>
using namespace std;
int main(){
    int a, b, c;
    cout << "Enter three numbers: ";
    cin >> a >> b >> c;

    if(a >= b) { // b can never be the greatest.   // Fix: Use `>=` to handle equal numbers
        if(a >= c) {
            cout << a << " is the largest";
        }
        else { // c>a>b
            cout << c << " is the largest";
        }
    }
    else { // a can never be the greatest bcoz Now we know b >= a
        if(b >= c) { // Fix: Use `>=` to correctly handle ties
            cout << b << " is the largest";
        }
        else { // c>b>a
            cout << c << " is the largest";
        }
    }

    return 0;
}