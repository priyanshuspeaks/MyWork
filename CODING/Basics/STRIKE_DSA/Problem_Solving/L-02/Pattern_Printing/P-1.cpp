// Print 5x5 square of stars
// *****
// *****
// *****
// *****
// *****

// Golden Rule : i + j ka relation n of something k terms m nikalo, that's it!
// eg: i+j = n+i => j=n

#include<iostream>
using namespace std;
int main(){
    int n;
    cout << "Enter number of lines for sq pattern print: ";
    cin >> n;

    for(int i=1; i<=n; i++){
        for(int j=1; j<=n; j++){
            cout << "*";
        }
        cout << endl;
    }
}