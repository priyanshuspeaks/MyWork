// ⭐️⭐️Passing array to the function is "Pass by Reference" (not pass by value as what we see in case of int x mtlb normal dabba)
#include<iostream>
using namespace std;

void change(int brr[]){
    brr[0] = 99;
}
int main(){
    int arr[3] = {1,2,3};
    //print
    for(int i=0; i<3; i++){
        cout << arr[i] << " ";
    }
    cout << endl;
    // passing Array to funcn to modify 1 element for checking is pass by value OR pass by reference :
    change(arr);

     //print again
    for(int i=0; i<3; i++){
        cout << arr[i] << " ";
    }

}