#include<iostream>
using namespace std;
int main(){
    int n;
    cout << "Enter a number : ";
    cin >> n;
    int original = n;
    int num =0;
    int i=0;
    while(n>0){
        int r = n%10;
        num = num*10 + r;
        n=n/10;
        i++; 
    }
    if(num==original) cout << "No. is Palindrome";
    else cout << "No is not Palindrome";
}