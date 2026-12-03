// 3 13 12 11 8
// 13 12 11 8
// 12 11 8
// 11 8
// 8
#include<iostream>
using namespace std;
int main(){
    int n;
    cout << "Enter size of array : ";
    cin >> n;

    int arr[n];
    for(int i=0; i<n; i++){
        cin >> arr[i];
        }
    for(int i=0; i<n; i++){
        for(int j=i; j<n; j++){
            cout << arr[j] << " ";
        }
        cout << endl;
    }
}