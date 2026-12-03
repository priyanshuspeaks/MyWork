// ⭐️⭐️ we use - string str = to_string(x) where x is any integer so that we can convert that int to string.
#include<iostream>
using namespace std;
int main(){
    int x = 92989451;
    string str = to_string(x);
    cout << str <<endl;
    str = str + " is my Admission No.";
    str = "BPS : " + str;
    cout << str << endl;
}