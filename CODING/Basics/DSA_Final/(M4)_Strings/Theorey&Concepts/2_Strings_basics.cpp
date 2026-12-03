#include<iostream>
#include<string>
using namespace std;
int main(){
    // Declaration and Initialisation (with or without space, no problem)
    string name = "Priyanshu"; // size = 10✅ not 9❌ bcoz null char is at index 9 (after 'u')
    cout << name << endl; // Priyanshu
    cout << name[0] << endl; // P
    cout << name[9] << endl; // null char (nothing)

    // Declaration:
    string str;
    //Input:
    // cin >> str; // ⭐️only valid if want to take input without space as cin bydefault stops taking input as it receive space as input.
    getline(cin,str); // ✅To get complete string with spaces
    // '\0' automatically added by compiler at the end after whatever you take string as input
    //print
    cout << str << endl;

    // Updation (as strings are Mutable)
    str[0] = 'T';
    cout << str;
    

}