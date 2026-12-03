#include<iostream>
using namespace std;
int main(){
    int n;
    cin >> n;

    int first = 0;
    int second = 1;
    int current = 0;

    if(n==1){
        cout << 0;
        return 0;
    }
    else if(n==2){
        cout << 1;
        return 0;
    }

    for(int i=1; i<=n-2; i++){
        current = first + second;
        first = second;
        second = current;
    }
    cout << current;
}
// 0 1 1 2 3 5 8 13 21 34