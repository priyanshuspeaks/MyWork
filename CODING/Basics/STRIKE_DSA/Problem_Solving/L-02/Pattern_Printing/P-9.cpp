// Pattern 9: Number Triangle
// 1
// 12
// 123
// 1234
// 12345

#include<iostream>
using namespace std;
int main(){
    int n;
    cout << "ENter height of triangle: ";
    cin >> n;
    
    for(int i=1; i<=n; i++){
        int num =1;
        for(int j=1; j<=i; j++){
            cout << num++;
        }
        cout << endl;
    }
}
