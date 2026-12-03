#include<iostream>
using namespace std;
int main(){
    int a,b;
    cout << "Enter 1st number : ";
    cin >> a;
    cout << "Enter 2nd number : ";
    cin >> b;

    int temp;
    // swapping
    temp=a;
    a=b;
    b=temp;

    cout << "After swapping : " << endl;
    cout << "a = " << a << endl;
    cout << "b = " << b << endl;

}