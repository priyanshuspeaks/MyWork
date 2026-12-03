#include<iostream>
using namespace std;

int main(){
    string str;
    cout << "Enter a binary number: ";
    cin >> str;

    cout << "1's Complement: ";
    for(int i = 0; i < str.length(); i++){
        if(str[i] == '1'){
            cout << '0';
        } else if(str[i] == '0'){
            cout << '1';
        } else {
            cout << "\nInvalid Input! Only 0 and 1 allowed.\n";
            return 1;
        }
    }

    return 0;
}