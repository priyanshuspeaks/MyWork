#include<iostream>
using namespace std;
int main(){
    int x,y,z;
    // cout << "Enter a number : ";
    cin >> x >> y >> z;
    if(x>y){
        if(x>z) cout << x << " is largest";
        else cout << z << " is largest";
    }
    else {
        if(y>z) cout << y << " is largest";
        else cout << z << " is largest";
    }
    
    
    
}