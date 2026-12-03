// Problem 1: Temperature Converter

#include<iostream>
using namespace std;
int main(){
    double c;
    cout << "Enter temp. in °C to convert in °F : ";
    cin >> c;

    double f = ((double)9/5)*c + 32;

    cout << c << "°C = " << f << "°F";
}