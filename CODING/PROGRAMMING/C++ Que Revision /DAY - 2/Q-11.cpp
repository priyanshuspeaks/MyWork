#include<iostream>
using namespace std;
int main(){
    string str;
    cout << "Enter a string : ";
    getline(cin,str);
    int size = str.size();
    for(int i=0; i<size/2; i++){
        int swap = str[i];
        str[i] = str[size-i-1];
        str[size-i-1] = swap;
    }
    cout << str;

}