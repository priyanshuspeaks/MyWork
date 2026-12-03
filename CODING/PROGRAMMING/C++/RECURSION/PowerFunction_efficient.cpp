#include<iostream>
using namespace std;

int power(int a, int b){
    if(b==1) return a;
    if(b==0) return 1; 
    int cal = power(a,b/2);
    if(b%2==0){
        return cal * cal;
    }
    else 
        return a * cal * cal;
}

int main(){
    
    int a,b;
    cout << "Enter the base a : ";
    cin >> a;
    cout << "Enter the power raised b : ";
    cin >> b;

    cout << "a^b is : " << power(a,b);
}