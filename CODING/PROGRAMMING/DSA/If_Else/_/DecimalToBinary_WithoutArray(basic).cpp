#include<iostream>
#include<cmath>
using namespace std;
int main(){
    int n;
    cout << "Enter a decimal number : ";
    cin >> n;
    long sum = 0;
    int i=0;
    while(n>0){
        int r = n%2;
        sum = sum + r*pow(10,i);
        n = n/2;
        i++;
    }
    cout << sum;
}