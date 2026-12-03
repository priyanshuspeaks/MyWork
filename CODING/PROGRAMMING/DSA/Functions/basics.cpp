#include<iostream>
using namespace std;
int fact(int n){ // 👉both Function Declaration & Function Defination, ⭐️ n -> parameter, 
    if(n==1 || n==0) return 1; // 👉everything inside curly bracket is ⭐️Function Defination (or function define) , 👉here inside if is called Base Condition
    return n*fact(n-1); // function return type is int, function calling itself is called Recursion.
}

void letsTry(); // Function declaration only

int main(){
    int num;
    cout << "Enter a number : ";
    cin >>num;
    cout << fact(num); // ⭐️Function call , ⭐️num -> argument, ⭐️Here passing of num to fact() is known as Pass by Value
    
    letsTry();
}

void letsTry(){ // function defination
    cout << endl << "Just to learn!" << endl;
}