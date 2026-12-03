#include<iostream>
using namespace std;
int main(){
    // for(int i=1; i<=5; i++){
    //     for(int j=1; j<=5-i; j++) cout << " ";
    //     for(int j=1; j<=i; j++) cout << "*";
    //     cout << endl;
    // }

    int numb = 1;
    for(int i=1; i<=5; i++){
        for(int j=0; j<5; j++){
            cout << numb++ << " ";
            
        }
        cout << endl;
    }
}