#include<iostream>
using namespace std;
int main(){
    string str; // Declaration of string
    cout << "Enter a string : ";
    // ⭐️cin >> str; // this will take input till space. As soon as space comes it will stop taking input bcoz cin thinks that input lena ho gya.
    // So if you want to take input with spaces then use getline function.
    getline(cin, str); // this will take input till enter key is pressed. It will take all the characters including space.
    
    cout << "String is : " << str << endl;

// M#2 to declare string :
    string str1 = "Hello World";
    cout << "String is : " << str1 << endl;
}