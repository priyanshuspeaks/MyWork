// To count number of vowels in string
#include<iostream>
using namespace std;
int main(){
    string str;
    cout << "Enter string (alphabets must be only in lower case) : ";
    getline(cin,str);

    int count =0;
    for(int i=0; i<str.length(); i++){
        if(str[i]=='a' || str[i]=='e' || str[i]=='i' || str[i]=='o' || str[i]=='u'){
            count ++;
        }
    }
    cout << "No. of vowels in string is : " << count << endl;
    



}