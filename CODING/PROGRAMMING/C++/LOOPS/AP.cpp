// print- 4,7,10,13,16... upto n
#include<iostream>
using namespace std;
int main(){
    int n;
    cout << "Enter number of terms in AP : ";
    cin >> n;
    for(int i=4; i<=3*n+1; i+=3){
        cout << i <<",";
    }
}