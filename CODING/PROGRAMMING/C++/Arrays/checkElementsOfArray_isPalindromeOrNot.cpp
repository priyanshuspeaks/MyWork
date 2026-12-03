#include<iostream>
using namespace std;
int main(){
    int n;
    cout << "Enter size of array : ";
    cin >> n;
    int arr[n];
    cout << "Enter elements in array : ";
    for(int i=0; i<n; i++){
        cin >> arr[i];
    }
    bool flag = true;
    int i=0, j=n-1;
    while(i<j){
        if(arr[i]!=arr[j]){ // jaise he ek bhe element pair equal nhi mila bool m note krke bahar nikal lenge
            flag = false;
            break;
        }
        i++;
        j--;
    }
    if(flag == true) cout << "Array is Palindrome";
    else cout << "Array is not Palindroem";

}