#include<iostream>
using namespace std;
int main(){
    long long n;
    cout << "Enter a Decimal number : "; 
    cin >> n;
    long long arr[10000];
    int i=0;
    while(n>0){
        int r =n%2;
        n = (n-r)/2;
        arr[i] = r;
        i++;
    }
    int count = i;
    for(int j=count-1; j>=0; j--){ // count -1 bcoz : index = elements -1
        cout << arr[j];
    }
}