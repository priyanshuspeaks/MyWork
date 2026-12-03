#include<iostream>
using namespace std;
int main(){
    int p;
    cout << "Enter your percentage : ";
    cin >> p;
    if(p>=81 && p<=100){
        cout << "Very Good";
    }
    else if(p>=61){ // && p<=80 not needed
        cout << "Good";
    }
    else if(p>=41 ){ // && p<=60 not needed
        cout << "Average";
    }
    else
        cout << "Fail";
}