#include<iostream>
using namespace std;
int main(){
    int x = 5;
    cout << x << endl;
    x++;
    cout << x << endl;
    x--;
    cout << x << endl;
    cout << x++ << endl; // post dectrement - First use than update
    cout << x << endl;
    cout << ++x << endl; // pre increment - First update than use
    cout << x << endl;
    cout << x-- << endl;
    cout << x << endl;
    cout << --x << endl;
    cout << x << endl;
}