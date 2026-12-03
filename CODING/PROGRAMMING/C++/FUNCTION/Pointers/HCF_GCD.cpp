#include<iostream>
using namespace std;

int min(int a,int b){
    if(a<b) return a;
    else return b;
}
int gcd(int x, int y){
    int store = 0;
    for(int i=1; i<=min(x,y); i++){
        if(x%i==0 && y%i==0) store = i;
    }
    return store;
}
    
int main(){
    int a,b;
    cout << "Enter 1st number : ";
    cin >> a;
    cout << "Enter 2nd number : ";
    cin >> b;
    int hcf = gcd(a,b);
    
    cout << "HCF of two number is : " << hcf;
}