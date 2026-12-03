#include<iostream>
using namespace std;
int main(){
    int n;
    cout << "Enter no. of rows : ";
    cin >> n;
    int print = 0;
    for(int i=1; i<=n; i++){
        for(int j=1; j<=i; j++){
            print++;
            cout << print << " ";
        }
        cout << endl;
    }
}