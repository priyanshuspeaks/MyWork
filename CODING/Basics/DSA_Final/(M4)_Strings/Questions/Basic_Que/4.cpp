//    Input a string and return the number of times the neighbouring characters are different from each other from both left and right side.

#include<iostream>
using namespace std;
int main(){
    string str;
    cout << "Enter a string: ";
    getline(cin,str);
    int n = str.size();
    int count =0;

    for(int i=1; i<n-1; i++){
        if(str[i]!=str[i+1] && str[i]!=str[i-1]) count++;
    }
    cout << count;

}