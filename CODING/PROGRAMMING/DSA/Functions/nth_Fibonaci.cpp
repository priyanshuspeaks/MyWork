#include<iostream>
using namespace std;
int fibo(int n){
    int first =0;
    int second = 1;
    int current;
    for(int i=1; i<=n-2; i++){
        current = first + second;
        first = second;
        second = current;
    }
    return current;
}

int main(){
    int n;
    cout << "Enter nth fibonaci term : ";
    cin >> n;

    cout << n<< "th fibonaki no. is : " << fibo(n);
}