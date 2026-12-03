// Return number of words in a string

// M#2 - can also do with stringstream

#include<iostream>
using namespace std;
int main(){
    string str;
    cout << "Enter a string: ";
    getline(cin,str);
    int n = str.size();
    int count =0;
    for(int i=0; i<n; i++){
        char prev;
        if(str[i]==' ' && prev!=' '){
            count++;
        }
        prev = str[i];
    }
    cout << count+1;
}