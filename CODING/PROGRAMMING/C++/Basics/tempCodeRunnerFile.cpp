#include<iostream>
using namespace std;
int main(){
    int x = 5;
    cout << x << endl; // 5 10 12 4 12 6 0
    x = 10;
    cout << x << endl;
    // x = x + 2;
    x += 2;
    cout << x << endl;
    // x = x - 8;
    x -= 8;
    cout << x << endl;
    // x = x * 3;
    x *= 3;
    cout << x << endl;
    // x = x / 2;
    x /= 2;
    cout << x << endl;
    // x = x % 3;
    x %= 3;
    cout << x << endl;
}