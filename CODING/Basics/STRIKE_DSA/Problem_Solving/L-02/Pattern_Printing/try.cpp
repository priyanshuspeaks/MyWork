#include <iostream>
using namespace std;

int main(){
    int n;
    cin >> n;
    int store = 0;
    for(int i = 1; i <= n; i++){
        for(int j=1; j<=n-i; j++){
            cout << " ";
        }
        for(int j=1; j<=2*i-1; j++){
            if(j<=i){
                 cout << j;
                 store = j;
            }
            else{
                cout << --store;
            }

        }
        cout << endl;
    }
}