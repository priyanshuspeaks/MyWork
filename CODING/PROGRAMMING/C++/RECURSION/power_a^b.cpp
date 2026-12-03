#include<iostream>
using namespace std;

int power(int a, int b){
    if(b==1) return a;
    if(b == 0) return 1;       // Handle a^0 = 1
    return a * power(a,b-1);
}
int main(){
    
    int a,b;
    cout << "Enter the base a : ";
    cin >> a;
    cout << "Enter the power raised b : ";
    cin >> b;

    cout << "a^b is : " << power(a,b);
}