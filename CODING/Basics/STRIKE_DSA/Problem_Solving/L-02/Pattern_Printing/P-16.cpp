// Pattern 16: Palindrome Number Triangle
//     1
//    121
//   12321
//  1234321
// 123454321

#include<iostream>
using namespace std;
int main(){
    int n;
    cin >> n;
    for(int i=1; i<=n; i++){
        int num=1;
        for(int j=1; j<=n-i; j++){
            cout << " ";
        }
        for(int j=1; j<=2*i-1; j++){
            if(j<=i){
            cout << num++;
        }
        else{
            cout << --num;
        }
        }
        cout << endl;
    }
}