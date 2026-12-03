// 4
// 4 3
// 4 3 2
// 4 3 2 1

#include<iostream>
using namespace std;
int main(){
    int n;
    cout << "Enter no. of rows : ";
    cin >> n;
    for(int i=1; i<=n ; i++){
        for(int j=n; j>=n-i+1; j--){
            cout << j << " ";
        }
        cout << endl;
    }
} 