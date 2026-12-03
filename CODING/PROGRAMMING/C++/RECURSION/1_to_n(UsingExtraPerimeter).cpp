
#include<iostream>
using namespace std;

void print(int b,int n){
    if(b>n) return;  // or (b==n+1)
    cout << b << " "; 
    print(b+1,n);
}

int main(){
    int n;
    cout << "Enter n : ";
    cin >> n;

    print(1,n); // funcn calling
}