#include<iostream>
using namespace std;
void swaped(int* x, int* y){
    int temp = *x;
    *x = *y;
    *y = temp;
}
int main(){
    int n;
    cout << "Enter size of an array : ";
    cin >> n;
    int arr[n];
    cout << "Enter elements in array : ";
    for(int i=0; i<n; i++){
        cin >> arr[i];
    }
    for(int i=0; i<=n/2; i++){
        // M-1 :
        swaped(&arr[i],&arr[n-1-i]);
        // M-2:
        // int temp = arr[i];
        // arr[i] = arr[n-1-i];
        // arr[n-1-i] = temp;

        // M-3: Build in swap funcn
        swap(arr[i],arr[n-1-i]);

    }

    for(int i=0; i<n; i++){
        cout << arr[i] << " ";
    }

}