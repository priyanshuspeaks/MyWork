#include<iostream>
using namespace std;
int main(){
    int n;
    cout << "Enter a number : ";
    cin >> n;
    if (n>=100 && n<=999)
        cout << "Number is a 3 digit number";
    else
        cout << "Number is not a 3 digit number";
}