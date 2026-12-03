// pattern :
// a
// ab
// abc
// abcd

#include<iostream>
using namespace std;
int main(){
    int n;
    cin >> n;
    for(int i =1; i<=n; i++){
        for(int j=1; j<=i; j++){
            cout << (char)(j+96);
        }
        cout << endl;
    }

// M#2 :⭐️🌟
    for(int i =1; i<=n; i++){
        for(int j=1; j<=i; j++){
            char ch = 'a' + j-1;
            cout << ch;
        }
        cout << endl;
    }

}