// Problem 4: Calculator

#include<iostream>
using namespace std;
int main(){
    int num1, num2;
    cout << "Enter 1st number: ";
    cin >> num1;
    cout << "Enter 2nd number: ";
    cin >> num2;

    char op;
    cout << "Enter operation to perform: ";
    cin>> op;

    if(op!='+' && op!='-' && op!='*' && op!='/' && op!='%') cout << "Invalid operator";
    else if(op=='+') cout << num1 + num2;
    else if(op=='-') cout << num1-num2;
    else if(op=='*') cout << num1*num2;
    else if(op=='%') cout << num1%num2;
    else {
        if(num2==0) cout << "Undefined (as You can't devide any number by zero)";
        else cout << num1/num2;
    }
}