// Pattern 4: Inverted Right Triangle
//     *
//    **
//   ***
//  ****
// *****

#include<iostream>
using namespace std;
int main(){
    int n;
    cout << "Enter number of lines: ";
    cin >> n;

    for(int i=1; i<=n; i++){
        for(int j=1; j<=n-i; j++){ // i+j=n
            cout << " ";
        }
        for(int j=1; j<=i; j++){ // i=j
            cout << "*";
        }
        cout << endl;
    }
}
