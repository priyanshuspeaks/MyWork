#include<iostream>
using namespace std;

int fact(int x){
    int product =1;
    for(int i=1; i<=x; i++){
        product *= i;
    }
    return product;    
}

int main(){
    int n,r;
    cout << "Enter n : ";
    cin >> n;

    cout << "Enter r : ";
    cin >> r;
  
    fact(n);
    int ncr = fact(n)/(fact(r)*fact(n-r));
    cout << "nCr is : " << ncr << endl;
}