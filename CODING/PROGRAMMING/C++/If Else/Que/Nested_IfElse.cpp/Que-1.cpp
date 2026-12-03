#include<iostream>
using namespace std;
int main(){
    int r;
    cout << "Enter age of Ram : ";
    cin >> r;
    int s;
    cout << "Enter age of Shyam : ";
    cin >> s;
    int a;
    cout << "Enter age of Ajay : ";
    cin >> a;
    if(r<=s){
        if(r<=a)
            cout << "Ram is youngest";
        else
            cout << "Ajay is youngest";
    }
    else{
        if(s<=a)
            cout << "Shyam is youngest";
            else
                cout << "Ajay is youngest";

    }
}