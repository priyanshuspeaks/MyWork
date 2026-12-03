// Pattern 8: Hollow Square
// *****
// *   *
// *   *
// *   *
// *****

#include<iostream>
using namespace std;
int main(){
    int n;
    cout << "Enter side of square: ";
    cin >> n;

    // M-1: Not good :(
    // for(int i=1; i<=n; i++){
    //     if(i==1 || i==n) {
    //         for(int i=1; i<=n; i++) cout << "*";
    //     }
    //     else{
    //         cout << "*";
    //         for(int j=1; j<=n-2; j++) cout << " ";
    //         cout << "*";
    //     }
    //     cout << endl;
    // }

    for(int i=1; i<=n; i++){
        for(int j=1; j<=n; j++){
            if(i==1 || i==n || j==1 || j==n) cout << "*";
            else cout << " ";
        }
        cout << endl;
    }
}