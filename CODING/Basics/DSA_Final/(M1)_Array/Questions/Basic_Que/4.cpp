// Find no. of elemnts greater that a given number in array
#include<iostream>
using namespace std;
int main(){
    int arr[] = {1,2,3,4,6,8,10};
    int x, count = 0;
    cout << "Enter a elemnt: ";
    cin >> x;

    for(int i=0; i<sizeof(arr)/4; i++){
        if(arr[i]>x) count++;
    }
    cout << "Elemnts greater than " << x << " is " << count;
}