// Max element in Array
#include<iostream>
using namespace std;
int main(){
    int arr[] = {10,20,48,46,99,37,2};
    int max = INT_MIN;
    for(int i=0; i<sizeof(arr)/4; i++){
        if(arr[i]>max) max = arr[i];
    }
    cout << "MAx element is : " << max;

}