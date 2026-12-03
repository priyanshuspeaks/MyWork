#include<iostream>
using namespace std;
int main(){
    int n;
    cout << "Enter size of array : ";
    cin >> n;
    int arr[n];
    cout << "Enter elements in array : ";
    int sum =0;
    for(int i=0; i<n; i++){
        cin >> arr[i];
        sum += arr[i];
    }
    cout << "sum is " << sum;
    cout << endl;
    cout << "Avg is " << float(sum)/n;


}