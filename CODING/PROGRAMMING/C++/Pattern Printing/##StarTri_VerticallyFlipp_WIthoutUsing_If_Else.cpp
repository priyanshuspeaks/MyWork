// without using if/Else condition

#include<iostream>
using namespace std;
int main(){
    
    int n;
    cout << "Enter no. of rows : ";
    cin >> n;
    for(int i=1; i<=n; i++){
        // Es way (method) mai sequence m print hoga so code ko sequence wise rakhna hoga - phyle spaces than stars (jab hm if/else condn se krte h to sequence mai rakhne ke koi jarurat nhi h)
        // Code ko 2 parts (2 questions) mai bata gya h jisme ke ek sspace wala ulta Triangle h and star wala sidha normal triangle h.
        for(int j=1; j<=n-i; j++){
            cout << " ";
        }
        for(int k=1; k<=i; k++){
            cout << "*";
        }
        cout << endl;
    }
}