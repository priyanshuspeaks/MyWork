// Problem 5: Grade Calculator

#include<iostream>
using namespace std;
int main(){
    int marks;
    cout<<"Enter your marks: ";
    cin>>marks;

    if(marks>100 || marks<0) cout<<"Invalid Marks";
    else if(marks >=90) cout<<"A+ grade";
    else if(marks>=80) cout<<"A grade";
    else if(marks>=70) cout<<"B+ grade";
    else if(marks>=60) cout<<"B grade";
    else if(marks>=50) cout<<"C grade";
    else if(marks>=40) cout<<"D grade";
    else cout << "F grade";
}