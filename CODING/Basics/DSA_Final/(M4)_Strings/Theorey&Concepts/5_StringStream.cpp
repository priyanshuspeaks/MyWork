// 🔥🔥stringstream
// What it deos that it extract each single word from the string saprately.
// syntax: ⭐️⭐️stringstream(str);

#include<iostream>
#include<sstream>
using namespace std;
int main(){
    string str;
    cout << "Enter a string: ";
    getline(cin,str);
    stringstream ss(str);
    string temp;

    while(ss>>temp){ // similar like cin >> n; -> ✨✨ss k through input le rhe h temp m
        cout << temp << endl;
    }
}