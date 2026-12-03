#include<iostream>
using namespace std;
int main(){
    int n;
    cout << "Enter a number : ";
    cin >> n;
    if((n%5==0 || n%3==0) && n%15!=0){
        cout << "Number is divisible by 5 or 3 but not by 15";
    }
    else if(n%15==0){
        cout << "Number is divisible by 15 (means divisible by 5 and 3 both)";
    }
    else{
        cout << "Number is not divisible by 5 or 3";
    }
}