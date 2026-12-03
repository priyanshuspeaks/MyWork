

#include<iostream>
using namespace std;
int main(){
    int arr[] = {2,4,3,44,56,32,99};
    int* ptr = arr; // ptr stores the address 1st elemnt of arr or say point at 1st elemnt of arr
    // Here int*ptr = &arr[0] ✅ but int* ptr = &arr ❌

    // 👉Access array elemnt using ptr -:
    // 🌟NOTE :ptr[i] is exactly the same as *(ptr + i)
    // same as arr[i] converted to *(arr+i) -> *((address of arr) + i*(size of int))
    ptr[0] = 100; 
    // Three ways to print or access elemnt of array:
    for(int i=0; i<sizeof(arr)/4; i++){
        // ✨M#1:
        cout << ptr[i];
        // ✨M#2:
        // cout << *(ptr + i);
        // ✨M#3:
        // cout << *ptr;
        // ptr++; 
        // Note: In method-3 pointer get lost so make sure to do ptr = arr again after the loop.
    }