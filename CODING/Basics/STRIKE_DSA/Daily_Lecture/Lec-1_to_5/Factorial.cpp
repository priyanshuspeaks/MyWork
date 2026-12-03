#include<iostream>
using namespace std;
int main(){
    int n;
    cout << "Enter a number: ";
    cin >> n;

    if(n<0){
        cout << "Negative number factorial doesn't exist";
        return 0;
    }
    else if(n<=1){
        cout << "factorail of " << n << " is " << 1;
        return 0;
    }

    long long fact = 1;
    for(int i=2; i<=n; i++){
        fact *= i;
    }
    cout << "factorail of " << n << " is " << fact;
}