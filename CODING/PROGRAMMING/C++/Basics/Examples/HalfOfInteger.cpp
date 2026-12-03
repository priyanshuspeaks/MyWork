#include<iostream>
using namespace std;
int main(){
    int n;
    cout << "Enter a number : ";
    cin >> n;
    float y = (float)n; // or float(3)
    //OR
    // static_cast<float>(3)
    cout << "Half of the number is : " << y/2;
}