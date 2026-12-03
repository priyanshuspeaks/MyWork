// Valid Anagram - LC 242
// Two strings are given, return true if one string is angram of other otherwise false
#include<iostream>
using namespace std;
int main(){
    string str1 = "priyanshu.speaks";
    string str2 = "anshu.aksspepriy";
    
    sort(str1.begin(),str1.end());
    sort(str2.begin(),str2.end());

    if(str1==str2) cout << "True";
    else cout << "False";
}