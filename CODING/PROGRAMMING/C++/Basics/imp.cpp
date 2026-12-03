#include<iostream>
using namespace std;
int main(){
    // double n1, n2;  // Changed to double for decimal division - mtlb agar two numbers integer m liya gya ho to agar divide krenge to decimal m calculate hoga eg: 5/2 = 2.5 if - double n1, n2; wherw n1=5 and n2=2

// If you declare both numbers as int, then division is integer division:
// If you declare one or both as double (or float), then division is floating-point division:

    cout<<5/2<<endl;
    cout<<5.0/2<<endl;
    cout<<5/2.0<<endl;
    cout<<5.0/2.0<<endl;
}