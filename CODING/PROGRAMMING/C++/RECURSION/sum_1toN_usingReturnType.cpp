#include<iostream>

int sum(int n){
    if(n==1) return 1;
    return n + sum(n-1);
}
using namespace std;
int main(){
    int n;
    cout << "Enter n : ";
    cin >> n;
    cout << "Sum is : " << sum(n);
}