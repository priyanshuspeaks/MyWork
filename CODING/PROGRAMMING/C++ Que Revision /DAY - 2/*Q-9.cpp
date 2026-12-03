#include<iostream>
using namespace std;
int main(){
    cout << "Enter string : ";
    string str;
    getline(cin,str);
    int size = str.size();
    bool flag = true;
    for(int i=0; i<size/2; i++){
        // char temp = str[i];
        if(str[i] != str[size - i-1]) flag = false;
        // str[size-1-i] = temp;
    }
    if(flag==true) cout << "String is palindrome";
    else cout << "Not palindrome";
}