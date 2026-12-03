#include<iostream>
using namespace std;
int main(){
    int n=5;
    //break
    for(int i=1; i<=n; i++){
        cout << "Hellow World" << endl;
        break;
        cout << i << " ";
    }
    //continue
    for(int i=1; i<=n; i++){
        if(i==3) continue;
        cout << i << " ";
    }
}