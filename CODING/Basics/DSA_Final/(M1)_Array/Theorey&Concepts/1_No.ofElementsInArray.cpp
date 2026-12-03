
#include<iostream>
using namespace std;
int main(){
    // ⭐️ M#1 : sizeof(arr)/sizeof(arr[0]);
    // i.e Here arr is array name and arr[0] is datatype of each individual elemnt of array (i.e 4)

    int arr[] = {3,4,2,34,42,44,54,84,37,27,25,48,38};
    cout << sizeof(arr)/4; // 13
}