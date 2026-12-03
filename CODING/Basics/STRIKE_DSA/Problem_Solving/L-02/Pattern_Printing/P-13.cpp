// Pattern 13: Binary Triangle
// 1
// 01
// 101
// 0101
// 10101

#include<iostream>
using namespace std;
int main(){
    int n;
    cout << "Enter height of triangle: ";
    cin >> n;

    // M#1: Normal
    bool num = 1;
    for(int i=1; i<=n; i++){
        for(int j=1; j<=i; j++){
            cout << num;
            num = !num;
        }
        cout << endl;
    }

    // M#2: Best
    for(int i=1; i<=n; i++){
        for(int j=1; j<=i; j++){
            if((i+j)%2==0) cout << "1";
            else cout << "0";
        }
        cout << endl;
    }
}
