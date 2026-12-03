// print- 4,7,10,13,16... upto n
#include<iostream>
using namespace std;
int main(){
    int n;
    cout << "Enter number of terms in AP : ";
    cin >> n;
    int temp = 4;
    for(int i=1; i<=n; i++){
        cout << temp <<",";
        temp += 3;
    }
}