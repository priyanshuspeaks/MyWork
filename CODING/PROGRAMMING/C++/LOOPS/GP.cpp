// Print - 5,15,45,135,405....upto n
#include<iostream>
using namespace std;
int main(){
    int n;
    cout << "Enter number of terms in GP : ";
    cin >> n;
    int temp = 5;
    for(int i=1; i<=n; i++){
        cout << temp << ",";
        temp *= 3;
    }
}