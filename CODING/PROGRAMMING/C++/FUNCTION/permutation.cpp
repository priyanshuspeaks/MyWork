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
    int npr = fact(n)/fact(n-r);
    cout << "nPr is : " << npr << endl;
}