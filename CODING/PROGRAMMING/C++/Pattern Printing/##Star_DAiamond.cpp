#include<iostream>
using namespace std;
int main(){
    int n;
    cout << "Enter no. of rows (odd no. only) : ";
    cin >> n;
    if(n%2==0){
        cout << "Invalid input";
        return 0;
    }
    int mid = n/2+1;

    for(int i=1; i<=mid; i++){
        for(int j=1; j<=mid-i; j++){
            cout << " ";
        }
        for(int k=1; k<=2*i-1; k++){
            cout << "*";
        }
        cout << endl;
    }

    int N = mid-1;
    for(int i=1 ; i<=N; i++){
        for(int j=1; j<=i; j++){
            cout << " ";
        }
        for(int k=1; k<=2*N-2*i+1; k++){
            cout << "*";
        }
        cout << endl;
    }
}