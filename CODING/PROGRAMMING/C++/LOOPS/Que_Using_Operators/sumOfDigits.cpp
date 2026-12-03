#include<iostream>
using namespace std;

int main(){
    int n;
    cout << "Enter a number : ";
    cin >> n;
    int r=1;
    int store = 0;
    while(n>0){
        r = n%10;
        store += r;
        n=n/10;
    }
    cout << store;
}