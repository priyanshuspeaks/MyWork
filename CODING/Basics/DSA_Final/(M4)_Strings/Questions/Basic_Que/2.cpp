// Reverse first half of a even string

#include<iostream>
#include<string>
using namespace std;
int main(){
    string str;
    cout << "Enter a string of even length: ";
    getline(cin,str);
    int len = str.size();
    reverse(str.begin(), str.begin() + len/2);
    cout << str;
}