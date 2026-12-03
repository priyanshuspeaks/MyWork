// Pattern 7: Diamond
//     *
//    ***
//   *****
//  *******
// *********
//  *******
//   *****
//    ***
//     *

#include<iostream>
using namespace std;
int main(){
    int n;
    cout << "Enter size of Diamond (odd number only): ";
    cin >> n;
    if(n%2==0){
        cout << "Even input not valid";
        return 0;
    }
    // upper 
    for(int i=1; i<=n; i++){
        for(int j=1; j<=n-i; j++){
            cout << " ";
        }
        for(int j=1; j<=2*i-1; j++){
            cout << "*";
        }
        cout << endl;
    }
    // lower
    for(int i=n-1; i>=1; i--){
        for(int j=1; j<=n-i; j++){
            cout << " ";
        }
        for(int j=1; j<=2*i-1; j++){
            cout << "*";
        }
        cout << endl;
    }
}