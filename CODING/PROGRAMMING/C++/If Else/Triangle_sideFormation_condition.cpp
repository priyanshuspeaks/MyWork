// Take three numbers in put and tell if they can be the sides of a triangle
#include<iostream>
using namespace std;
int main(){
    int a,b,c;
    cout << "Enter the three sides of the triangle : ";
    cin >> a >> b >> c; // ⭐️
    if(a+b>c && b+c>a && c+a>b){
        cout << "The sides can form a triangle";
    }
    else{
        cout << "The sides cannot form a triangle";
    }

    // •	The triangle inequality theorem states that all three inequalities must be true simultaneously:

}