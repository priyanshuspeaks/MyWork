#include<iostream>
using namespace std;
int main(){
    // str = str + "Anything"  or  str = "Anything" + str;   -> To add anything before or after directly
    string str = "Priyanshu";
    cout << str << endl;
    str += " Kumar Sah";
    cout << str << endl;
    str = "Myself " + str;
    cout << str << endl;
}