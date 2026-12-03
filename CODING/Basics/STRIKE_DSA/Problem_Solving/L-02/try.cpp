#include<iostream>
using namespace std;
int main(){
    int n;
    cin >> n;
    for(int i=1; i<=n; i++){
        // Loop 1: Spaces (n-i times)
        for(int j=1; j<=n-i; j++){
            cout << " ";
        }
        // Loop 2: Numbers (ascending 1 to i + descending i-1 to 1)
        for(int j=1; j<=2*i-1; j++){
            if(j <= i)
                cout << j;
            else
                cout << (2*i-j);
        }
        cout << endl;
    }
    return 0;
}
