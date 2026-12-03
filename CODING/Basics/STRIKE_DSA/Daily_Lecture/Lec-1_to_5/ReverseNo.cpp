#include<iostream>
using namespace std;
int main(){
    int n;
    cout << "Enter a number: ";
    cin >> n;

    int ans = 0;

    while(n!=0){
        int lastdig = n%10;
        ans = ans*10 + lastdig;
        n /= 10;
    }
    cout << ans;
}