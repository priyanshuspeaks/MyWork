#include<iostream>
using namespace std;
int main(){
    int n;
    cout << "Enter a number : ";
    cin >> n;
    int count =0;
    for(int i=2; i*i<=n; i++){
        if(n%i==0) count++;
    }
    if(n<=1) cout << "Not a prime No.";
    else if(count==0) cout << "Prime No.";
    else cout << "Not a prime No.";
}