#include<iostream>
using namespace std;

void Rshift(int n, int arr[]) {
    int temp = arr[n-1];  // Step 1: store last element

    for(int i = n-1; i > 0; i--) {   // Step 2: shift each element to the right
        arr[i] = arr[i-1]; // yha hum last se start kr rhe h and then goes towars first element in each itration
    }

    arr[0] = temp;  // Step 3: place last element at first position

    for(int i = 0; i < n; i++) {
        cout << arr[i] << " ";
    }
}

int main() {
    int n;
    cout << "Enter size of array : ";
    cin >> n;

    int arr[n];
    for(int i = 0; i < n; i++) {
        cin >> arr[i];
    }

    Rshift(n, arr);  // Rotate and print

    return 0;
}
// 👉 M#2
// #include<iostream>
// using namespace std;
// void Rshift(int n,int arr[]){
//     int store =arr[0];
//     for(int i=0; i<n-1; i++){
//             int nextElement = arr[i+1];
//             arr[i+1] = store;
//             store = nextElement ;
//     }
//     arr[0] = store;
//     for(int i=0; i<n; i++){
//         cout << arr[i] << " ";
//     }

//     return;
// }
// int main(){
//     int n;
//     cout << "Enter size of array : ";
//     cin >> n;

//     int arr[n];
//     for(int i=0; i<n; i++){
//         cin >> arr[i];
//     }
//     Rshift(n,arr);

// }