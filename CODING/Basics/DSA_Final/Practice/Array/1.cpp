// You are given an integer array arr of size n.
// Your task is to move all the zeros present in the array to the end, while maintaining the relative order of the non-zero elements.

#include<iostream>
using namespace std;
int main(){
    int arr[] = {0,22,43,0,93,0,0,32,0,1,2,3,0};
    int index=0;
    int size = sizeof(arr)/sizeof(arr[0]);
    for(int i=0; i<size; i++){
        if(arr[i]!=0){
            arr[index] = arr[i];
            index++;
        }
    }

    while(index<size){
        arr[index++] = 0;
    }

    for(int i=0; i<size; i++){
        cout << arr[i] << " ";
    }
}