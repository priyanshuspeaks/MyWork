#include<iostream> 
using namespace std;
int main(){
    int n;
    cout << "Enter a number to print its table : ";
    cin >> n;
    for(int i=1; i<=10; i++){
        cout << n * i << endl;
    }
}