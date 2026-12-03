#include<iostream>
using namespace std;
int main(){
    float r;
    cout << "Enter the radius of the sphere : ";
    cin >> r;
    // float vol = (4*3.14*r*r*r)/3;
    float vol = 4.00/3*3.14*r*r*r;
    cout << "The volume of sphere is : " << vol << endl;
}