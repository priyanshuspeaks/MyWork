#include<iostream>
using namespace std;
int main(){
    int n;
    cout << "Enter a number : ";
    cin >> n;
    int store = 0;
    while(n>0){
        int r = n%10;
        if(r%2==0) store += r;
        n = n/10;
    }
    cout << store;
}