#include<iostream>
using namespace std;
int main(){
    int n;
    cout << "Enter a number : ";
    cin >> n;
    int num =0;
    int i=0;
    while(n>0){
        int r = n%10;
        num = num*10 + r;
        n=n/10;
        i++; 
    }
    cout << num;
}