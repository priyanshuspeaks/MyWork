// Pattern 2: Right Triangle (Increasing)

// *
// **
// ***
// ****
// *****

#include<iostream>
using namespace std;
int main(){
    int n;
    cout << "Enter number of lines for rt triangle pattern print: ";
    cin >> n;

    for(int i=1; i<=n; i++){
        for(int j=1; j<=i; j++){
            cout << "*";
        }
        cout << endl;
    }
}