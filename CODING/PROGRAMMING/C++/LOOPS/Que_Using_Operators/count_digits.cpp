#include<iostream>
using namespace std;
int main(){
    
    int n;
    cout << "Enter a number : ";
    cin >> n;

    if(n==0){
        cout << "1";
        return 0;
    }

    if(n<0){
        n *= -1;
    }
    
    int count =0;
    while(n>0){
        count++;
        n=n/10;
    }
    cout << count;
}