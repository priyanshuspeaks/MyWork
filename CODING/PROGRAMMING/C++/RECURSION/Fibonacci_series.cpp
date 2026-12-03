#include<iostream>
using namespace std;

int fibo(int n){
    if(n==2 || n==1) return n-1;
    return fibo(n-1) + fibo(n-2);
}

int main(){
    int n;
    cout << "Enter nth fibonacci term : ";
    cin >> n;

    // 0,1,1,2,3,5,8,13,21,34,...
    cout << fibo(n);
}