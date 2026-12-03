#include<iostream>
using namespace std;
int main(){
    int n;
    cout << "Enter a number : ";
    cin >> n;

    if(n<2){
        cout << "Not a Prime No";
        return 69;
    }
   
    for(int i=2; i<=n/2; i++){
        if(n%i==0){
            cout << "Not a Prime No";
            return 0;
        }
    }
    cout << "Prime No";
}