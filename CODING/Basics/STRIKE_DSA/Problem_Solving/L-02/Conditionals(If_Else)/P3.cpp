// Problem 3: Positive, Negative, or Zero

#include<iostream>
using namespace std;
int main(){
    int n;
    cout << "Enter a number: ";
    cin >> n;

    if(n>0) cout << n << " is Positive";
    else if(n<0) cout << n << " is Negative";
    else cout << n << " is zero";
}