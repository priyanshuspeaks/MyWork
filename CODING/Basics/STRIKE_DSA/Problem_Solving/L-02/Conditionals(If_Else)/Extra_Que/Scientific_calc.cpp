#include<iostream>
#include<cmath>
using namespace std;

int fact(int n){
    int result = 1;
    for(int i=n; i>1; i--){
        result *= i;
    }
    return result;
}

int main(){
    while(true){
        cout << "\n\n===== SCIENTIFIC CALCULATOR =====\n";
        cout << "1. Addition\n";
        cout << "2. Subtraction\n";
        cout << "3. Multiplication\n";
        cout << "4. Division\n";
        cout << "5. Modulo\n";
        cout << "6. Power (a^b)\n";
        cout << "7. Square Root\n";
        cout << "8. Log10\n";
        cout << "9. Natural Log (ln)\n";
        cout << "10. Sin\n";
        cout << "11. Cos\n";
        cout << "12. Tan\n";
        cout << "13. Factorial\n";
        cout << "14. Exponential (e^x)\n";
        cout << "15. Absolute Value\n";
        cout << "0. Exit\n";

        cout << "\nChoose an option: ";

        int choice;
        cin >> choice;

        int a, b;

        if(choice==0) {
            cout << "Exiting calculator.."; return 0;
        }
        
        switch(choice){
            case 1:
            cout << "Enter two number: ";
            cin >> a >> b;
            cout << a+b;
            break;

            case 2:
            cout << "Enter two number: ";
            cin >> a >> b;
            cout << a-b;
            break;

            case 3:
            cout << "Enter two number: ";
            cin >> a >> b;
            cout << a*b;
            break;

            case 4:
            cout << "Enter two number: ";
            cin >> a >> b;
            if(b==0) cout << "Undefined (as can't divide any number by zero)";
            else cout << a/b;
            break;

            case 5:
            cout << "Enter two number: ";
            cin >> a >> b;
            cout << a%b;
            break;

            case 6:
            cout << "Enter base and exponent: ";
            cin >> a >> b;
            cout << pow(a,b);
            break;

            case 7:
            cout << "Enter a number: ";
            cin >> a;
            if(a<0) cout << "Invalid input";
            else cout << sqrt(a);
            break;

            case 8:
            cout << "Enter a number: ";
            cin >> a;
            if(a<=0) cout << "Invalid input";
            else cout << log10(a);
            break;

            case 9:
            cout << "Enter a number: ";
            cin >> a;
            if(a<=0) cout << "Invalid input";
            else cout << log(a);
            break;

            case 10:
            cout << "Enter angle (in degree): ";
            cin >> a;
            cout << sin(a * M_PI / 180); // M_PI = 3.14159265358979323846 // It is value of pie
            break;

            case 11:
            cout << "Enter angle (in degree): ";
            cin >> a;
            cout << cos(a * M_PI / 180);
            break;

            case 12:
            cout << "Enter angle (in degree): ";
            cin >> a;
            cout << tan(a * M_PI / 180);
            break;

            case 13:
            cout << "Enter a number: ";
            cin >> a;
            cout << fact(a);
            break;

            case 14:
            cout << "Enter a number: ";
            cin >> a;
            cout << exp(a);
            break;

            case 15:
            cout << "Enter a number: ";
            cin >> a;
            cout << fabs(a);
            break;

            default:
            cout << "Invalid choice!";

        }

    }
}