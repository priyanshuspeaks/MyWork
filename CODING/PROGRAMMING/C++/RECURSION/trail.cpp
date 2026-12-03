#include<iostream>
using namespace std;

void print(int n, int s){
    if(s>n) return;
    cout << s;
    print(n,s+1);
}
int main(){
    int n;
    cout << "Enter n : ";
    cin >> n;

    print(n,1);
}