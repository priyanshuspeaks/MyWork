// Pattern 14: Alphabet Triangle
// A
// AB
// ABC
// ABCD
// ABCDE

#include<iostream>
using namespace std;
int main(){
    int n;
    cout << "Enter number of lines: ";
    cin >> n;

    
    for(int i=1; i<=n; i++){
        // int num=65;
        char ch = 'A';
        for(int j=1; j<=i; j++){
            // cout << char(num);
            // num++;
            cout << ch;
            ch++;
        }
        cout << endl;
    }
}