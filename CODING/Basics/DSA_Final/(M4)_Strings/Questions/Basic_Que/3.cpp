// Input string of even length and return second half of string using inbuild substr function
#include<iostream>
#include<string>
using namespace std;
int main(){
    string str;
    getline(cin,str);
    int len = str.size();
    cout << str.substr(len/2);
    
}