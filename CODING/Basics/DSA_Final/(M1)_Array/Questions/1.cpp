// 2nd max element in array
#include<iostream>
using namespace std;
int main(){
    int arr[] = {10,20,4,2,99,88,149,34,22,111};
    int max = INT_MIN, max2nd = INT_MIN;
    for(int i=0; i<sizeof(arr)/4; i++){
        if(arr[i]>max) max = arr[i];
    }
    for(int i=0; i<sizeof(arr)/4; i++){
        if(arr[i]>max2nd && arr[i]!=max) max2nd = arr[i];
    }
    cout << "2nd max elemnt is " << max2nd;
}