// Without using return.
#include<iostream>
using namespace std;

void sum(int n,int s){
    if(n==0){
        cout << "Sum is : " << s;
        return;
    }
    sum(n-1,s+n);
}

// int sum(int n,int s){
//     if(n==0) return s;
//     return sum(n-1,s+n);
// }

int main(){
    int n;
    cout << "Enter n : ";
    cin >> n;

    sum(n,0);
    // cout << "Sum is : " << sum(n,0);

    
}