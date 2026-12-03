// Factor other than the number itself 
#include<iostream>
using namespace std;
int main(){
    int n;
    cout << "Enter a number : ";
    cin >> n;

// M-1 :    
    // int fact = 0;
    // for(int i=1; i<=n/2; i++){
    //     if(n%i==0) fact = i;
    // }
    // cout << "Factorial of the given number is : " << fact;

// M-2 :
    for(int i = n/2 ; i>0; i--){
        if(n%i==0){
            cout << "Highest factor of the given number is : " << i;
            break;
        }
    }
}