#include<iostream>
using namespace std;
int main(){
    string str;
    getline(cin,str);

// M#1 : To print :
    cout << str << endl;

// M#2 : To print :
    int size = str.length();
    for(int i=0; i<size; i++){
        cout << str[i];
    }

}