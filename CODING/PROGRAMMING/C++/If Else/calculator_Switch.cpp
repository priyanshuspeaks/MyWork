#include<iostream>
using namespace std;
int main(){
    float n1;
    cin >> n1;
    float n2;
    cin >> n2;
    char op;
    cin >> op;

    if(op!='+' && op!='-' && op!='*' && op!='/'){
        cout << "Invalid operator";
        return 0;
    }
    //NOTE : In switch >,>=,<,<= cant be performed. It can perform == operations.
    switch(op){
        case '+': // case something - where something can be int,char. ⭐️⭐️ Float,string etc not allowed
            cout << n1+n2;
            break; // using break bcoz agar koi bher ek execute hua to niche ke sare automatic execute hoenge
        case '-':
            cout << n1-n2;
            break;
        case '*':
            cout << n1*n2;
            break;
        case '/':
            cout << n1/n2;
            break;
        default:
            cout << "Invalid Operator";
            break;
    }
}