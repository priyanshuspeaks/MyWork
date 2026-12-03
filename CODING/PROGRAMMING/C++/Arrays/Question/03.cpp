// count the number of elements in given array greater than a given number x.
#include<iostream>
using namespace std;
int main(){
    int n;
    cout << "Enter size of array : ";
    cin >> n;
    cout << "Enter elements in array : " << endl;
    int arr[n];
    for(int i=0; i<n; i++){
        cin >> arr[i];
    }
    int num;
    cout << "Enter a number :  ";
    cin >> num;
    
    int count =0;
    for(int i=0; i<n; i++){
        if(arr[i] > num) count++;
    }
    cout << "Number of elements greater than " << num << " are : " << count;
}