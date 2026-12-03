#include <iostream>
using namespace std;

int main() {
    double n1, n2;   // use double for decimal support
    cout << "Enter 1st no : ";
    cin >> n1;
    
    cout << "Enter 2nd no : ";
    cin >> n2;

    char op;
    cout << "Enter an operator (+ - * /): ";
    cin >> op;

    if (op == '+')
        cout << n1 + n2;
    else if (op == '-')
        cout << n1 - n2;
    else if (op == '*')
        cout << n1 * n2;
    else if (op == '/'){
        if (n2 == 0)
            cout << "Error: Division by zero!";
        else
            cout << n1 / n2;
    }
    else
        cout << "Invalid Operator";
}