
#include<iostream>
#include<cmath>
using namespace std;
int main(){
    long long n;
    cout << "Enter a binary number: ";
    cin >> n;

    long long num = 0;
    int i=0;
    while(n!=0){
        int lastdig = n%10;

        if(lastdig!=0 && lastdig!=1){
            cout << "Invalid! (Not a Binary Number)";
            return 0;
        }

        num = num + lastdig*pow(2,i);
        n /=10;
        i++;
    }
    cout << num;
}

