//    A
//   AB
//  ABC
// ABCD

#include<iostream>
using namespace std;
int main(){
    int n;
    cout << "Enter no. of rows : ";
    cin >> n;

// M#1 : Best
    for(int i=1; i<=n; i++){
        for(int j=1; j<=n-i; j++){
            cout << " ";
        }
        for(int k=1; k<=i; k++){
            cout << (char)(k+64);
        }
        cout << endl;
    }


// M#2 :
    for(int i=1; i<=n; i++){
        int l=1;
        for(int j=1; j<=n; j++){
            if(j<=n-i) cout << " ";
            else{
                cout << (char)(l+64);
                l++;
            }
        }
        cout << endl;
    }
}