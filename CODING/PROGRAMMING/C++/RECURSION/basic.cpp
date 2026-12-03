// What is the use of Recursion
// 1. for loop ke replecement
// 2. koi bari problem m agar muje pta h choti problem ka ans ye h to bari ka uske help se nikal skte h
#include<iostream>
using namespace std;

void print(int n){
    if(n==0) return; // base condition to stop the recursion
    cout << n << " "; // apna kam krwaya
    print(n-1); // next kaam recursion pe chor diya (bcoz : big problem is part of multiple small problems)
}
int main(){
    int n;
    cout << "Enter n : ";
    cin >> n;

    print(n);// funcn calling
}