#include<iostream>
using namespace std;
int main(){

// 1.⭐️ str.push_back(' '); - To add any extra character at the end of string.
    string str = "Priyanshu";
    cout << str << endl;
    str.push_back('a');
    cout << str << endl;

// 2.⭐️ str.pop_back(); - End se ek character remove krne k liye
    str.pop_back();
    cout << str << endl;

// 3.⭐️ str.append("xyz lmnop");
    str.append(" Kumar Sah");
    cout << str << endl;

// 4.⭐️ str.clear(); - To empty the string
    cout << str << "  " << str.length() << endl;
    str.clear();
    cout << str << "  " << str.length() << endl;

// 5.⭐️⭐️ tolower(str[i]);  // handle uppercase too means changes character of string to lower case. If want to change all characters in small case than use this in loop.

}