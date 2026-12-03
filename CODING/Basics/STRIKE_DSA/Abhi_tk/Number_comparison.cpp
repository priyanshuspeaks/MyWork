#include<iostream>
using namespace std;
int main(){
    int num1, num2;
    cout << "Enter two number : " ;
    cin >> num1;

    if(num1>num2) cout << num1 << " is largest";
    else if (num2>num1) cout << num2 << " is largest";
    else cout << "Both number are equal";
}