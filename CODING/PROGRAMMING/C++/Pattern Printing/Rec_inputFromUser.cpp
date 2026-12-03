#include<iostream>
using namespace std;
int main(){
    int l;
    cout << "Enter size of rows : ";
    cin >> l;
    int b;
    cout << "Enter size of column : ";
    cin >> b;
    for(int i=1; i<=l; i++){
        for(int  j=1; j<=b; j++){
            cout << "*";
        }
        cout << endl;
    }
    return 0;
}