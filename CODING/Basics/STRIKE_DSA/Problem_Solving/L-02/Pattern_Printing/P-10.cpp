// Pattern 10: Number Triangle (Same Number)
// 1
// 22
// 333
// 4444
// 55555

#include<iostream>
using namespace std;
int main(){
    int n;
    cout << "Enter height of triangle: ";
    cin >> n;
    int num =1;
    for(int i=1; i<=n; i++){
        for(int j=1; j<=i; j++){
            cout << num;
        }
        cout << endl;
        num++;
    }
}
