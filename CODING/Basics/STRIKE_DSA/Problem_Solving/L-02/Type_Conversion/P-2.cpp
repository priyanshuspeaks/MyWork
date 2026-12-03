// Problem 2: Grade Percentage - calculate percentage on basis of marks;

#include<iostream>
using namespace std;
int main(){
    int m1, m2, m3, m4, m5;
    cout << "Enter marks of 5 subjects : ";
    cin >> m1 >> m2 >> m3 >> m4 >> m5;

    cout << "Percentage is " << (double)(m1+m2+m3+m4+m5)/5;
}