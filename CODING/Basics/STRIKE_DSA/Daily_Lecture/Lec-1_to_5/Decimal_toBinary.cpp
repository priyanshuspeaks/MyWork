// Prime No.✅
// Factorial ✅
// Sum of digits ✅
// Reverse a number ✅
// Decimal to Binary ✅
// Binary to Decimal ✅
// LCM ✅
// HCF 
// Sqrt of number ✅
// Fibonacci number 
// Armstrong number 

#include<iostream>
#include<cmath>
using namespace std;
int main(){
    int n;
    cout << "Enter a number: ";
    cin >> n;

    // divedend = divisor * quotient + rem;
    // n = 2 * ? + n%2;
    // q = (n - (n%2)) / 2;

    long long num = 0;
    int i=1;
    while(n!=0){
        int rem = n%2;
        num = num + rem*pow(10,i);
        n /=2;
        i++;
    }

    // int num = 0;
    // bool flag = true;
    // int i = 0;
    // while(flag == true){
    //     if(n==1) flag = false;
    //     int rem = n%2;
    //     num = num + pow(10,i)*rem;
    //     n = n/2;
    //     i++;
    // }

    cout << num;
}

