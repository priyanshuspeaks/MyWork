// pattern :
// aaaa
// bbbb
// cccc
// dddd

#include<iostream>
using namespace std;
int main(){
    int n;
    cin >> n;
    for(int i =1; i<=n; i++){
        for(int j=1; j<=n; j++){
            cout << (char)(i+96);
        }
        cout << endl;
    }

// M#2 :⭐️🌟
    for(int i =1; i<=n; i++){
        char ch = 'a' + i-1;
        for(int j=1; j<=n; j++){
            cout << ch;
        }
        cout << endl;
    }

}