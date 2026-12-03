#include<iostream>
using namespace std;

int large(int n1, int n2){
    if(n1>n2) return n1;
    else return n2;
}

int main(){
    int n1,n2;
    cout << "Enter 1st number: ";
    cin >> n1;
    cout << "Enter 2nd number: ";
    cin >> n2;

    if(n1 == 0 || n2 == 0){
    cout << "LCM of (" << n1 << "," << n2 << ") is 0";
    return 0;
    }

    int i=large(n1,n2);
    while(1){
        if(i%n1==0 && i%n2==0){
            cout << "LCM of (" << n1 << "," << n2 << ") is " << i;
            return 0;
        }
        i++;
    }
}