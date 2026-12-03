// Example 2: Sum Until User Enters 0

#include<iostream>
using namespace std;

int main(){
    int sum=0;
    int n;
    cout << "Enter numbers: ";
    while(true){
        cin >> n;
       if(n==0) break;
       else sum += n;
    }
    cout << "Total sum is: " << sum;
}