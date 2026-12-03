// Take number as input and count the number of digits in it
#include<iostream>
using namespace std;
int main(){
    // // M#1:
    // string str;
    // cout << "Enter a number: ";
    // getline(cin,str);
    // int len = str.size();
    // cout << "No. of digits is " << len;

    // M#2:
    int n;
    cout << "Enter a number: ";
    cin >> n;
    string str = to_string(n);
    cout << "No. of digits is " << str.size();
}