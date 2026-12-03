#include<iostream>
using namespace std;
void swap(int &a, int &b){
    int temp = a;
    a = b;
    b = temp;
}
int main(){
    int arr[] = {50,40,10,20,30};

    for(int i=0; i<5-1; i++){
        int small = INT_MAX;
        int index = 0;
        for(int j=i; j<5; j++){
            if(arr[j]<small){
                small = arr[j];
                index = j;
            }
        }
        swap(arr[i],arr[index]);
    }

    for(int i=0; i<5; i++){
        cout << arr[i] << " ";
    }
}