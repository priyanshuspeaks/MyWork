// Print all the words in a string in different lines

// M#2 - can also do with stringstream

#include<iostream>
using namespace std;
int main(){
    string str;
    cout << "Enter a string: ";
    getline(cin,str);
    int n = str.size();
    int start = 0;
    int end = 0;
    for(int i=0; i<n; i++){
        if(str[i]==' '){
            if(str[i-1]==' ') continue;
            cout << endl;
            continue;
        }
        else{
            cout << str[i];
        }
    }   
}