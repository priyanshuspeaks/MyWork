#include<iostream>
using namespace std;
int main(){
    // NOTES:
    //⭐️1. Declaring an array:
    int n = 5;
    int arr[n];
    for(int i=0; i<n; i++) cin >> arr[i];
    int brr[] = {1,11,22,33,44,55,66,77,88,99}; // by default soze = 10;

    //⭐️2. Size of array :
    int size = sizeof(brr)/4;
    // Here sizeof() operator counts every byte of the memory. So here we r dividing bcoz int captures 4 byte each.

    //⭐️3. Address of an Array :
    cout << &arr << endl;
    // or
    cout << arr << endl;

    //⭐️4. Proof of Continious Memory Allocation in an Array:
    for(int i=0; i<n; i++) cout << &arr[i] << endl;
    // 0x16b446d40
    // 0x16b446d44
    // 0x16b446d48
    // 0x16b446d4c
    // 0x16b446d50

}