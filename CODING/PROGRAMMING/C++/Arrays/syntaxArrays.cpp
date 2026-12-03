
#include<iostream>
using namespace std;
// Arrays in C++ :
// 1. Arrays are used to store multiple values in a single variable, instead of declaring separate variables for each value.
// 2. An array is a special variable, which can hold more than one value at a time.
// 3. An array is a collection of variables of the same type.

int main(){
    // Arrays of Characters :
    int arr[5] = {2,4,6,8,1}; // {Declaration + Initialisation} - 5 arr dabba bna jisme ke 2,4,6,8,1 continious manner m value initialised hue variables m
    printf("%d\n",arr[4]); // 4 is the index of fifth variable in 5 arr variables (For Eg : 0 is the index of first variable in 5 arr variables)
    arr[4] = 100; // updation of value of 4th index of array.
    printf("%d\n",arr[4]);

    //Arrays of Float :
    float a[3] = {2.7,4.9,5.1};
    printf("%f\n",a[1]);

    // Character Arrays :
    char ar[4] = {'y','p','%','#'};
    printf("%c\n",ar[3]);
    ar[2] = '!';
    printf("%c\n",ar[2]);
}