#include<iostream>
using namespace std;
void find(int n, int* ptr1, int* ptr2){
    *ptr2 = n%10;
    while(n>9){ // or n>=10 bcoz 10 hote he number 2 digit ban jata h
        n=n/10;
    }
    *ptr1 = n;
}
int main(){
    int n;
    cout << " Enter a No. : ";
    cin >> n;
    int firstDigit, lastDigit;
    int* ptr1 = &firstDigit;
    int* ptr2 = &lastDigit;

    find(n, ptr1, ptr2);
    cout << "1st digit : " << firstDigit << endl;
    cout << "last digit : " << lastDigit;
}