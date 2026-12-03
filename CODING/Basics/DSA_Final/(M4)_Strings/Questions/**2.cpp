// Find the character which is occuring most number of times in a string

#include<iostream>
using namespace std;
int main(){
    string str;
    cout << "Enter a string: ";
    getline(cin,str);
    // sort(str.begin(),str.end());

    int n = str.size();

    if(n == 0){
    cout << "String is empty";
    return 0;
    }

    int ascii[256] ={0}; // automatically at every 256 places 0 get filled.

    for(int i=0; i<n; i++){
        ascii[str[i]]++;
    }

    int maxIndx = 0;
    for(int i=0; i<256; i++){
        if(ascii[i]>ascii[maxIndx]) maxIndx = i;
    }

    cout << "Most occuring character is " << (char)maxIndx;

}