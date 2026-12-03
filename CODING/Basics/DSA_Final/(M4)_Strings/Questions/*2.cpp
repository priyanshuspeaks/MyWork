// Given a string consisting of lowercase english alphabet . Print the character that is occuring most number of times (with no. of times it occuring).

#include<iostream>
#include<vector>
using namespace std;
int main(){
    string str;
    cout << "Enter a string with only lowercase alphabet : ";
    getline(cin,str);
    vector<int>v(26);

    for(int i=0; i<str.size(); i++){
        v[(int)str[i]-97]++;
    }

    int max = 0;
    for(int i=0; i<26; i++){
        if(v[i]>max) max= v[i];
    }

    for(int i=0; i<26; i++){
        if(v[i]==max) cout << (char)(i+97) << " -> "  << max << endl;
    }

    // cout << (char)(97+i);
}