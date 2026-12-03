#include<iostream>
using namespace std;
int main(){
    int n;
    cout << "Enter a number : ";
    cin >> n;
    for(int i=2; i<=n/2; i++){
        if(n%i==0){
            cout << "Given number is Composite";
            return 0;
        }
    }
    if(n==1) 
        cout << "Nethier Prime nor Composite";
    else 
        cout << "Given number is Prime";




// // M#2 : using extra variable - bool
//     bool flag = true;
    
//     for(int i=2; i<=n/2; i++){
//         if(n%i==0){
//             flag = false;
//         }
//     }
    
//     if(n==1) 
//         cout << "Nethier Prime nor Composite";
//     if(flag==false) 
//         cout << "Given number is Composite";
//     else 
//         cout << "Given number is Prime";
}



