#include<iostream>
using namespace std;

int fact(int x){
    int product =1;
    for(int i=1; i<=x; i++){
        product *= i;
    }
    return product;
}

int ncr(int n,int r){
    return fact(n)/(fact(r)*fact(n-r));
}

int main(){
    int n;
    cout << "Enter number of rows : ";
    cin >> n;

    for(int i=0; i<=n; i++){
        for(int k=1; k<=n-i; k++){ // for spaces(wala triangle)
            cout << " ";
        }
        for(int j=0; j<=i; j++){ // for numbers of pascal triangle without any arrangement
            cout << ncr(i,j) << " ";
        }
        cout << endl;
    }
}
