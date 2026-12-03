#include<iostream>
using namespace std;
int main(){
    // It it mandatory to give no. of columns (can skip no. of rows) while declaring and initialising both at the same time.
    int arr[3][4]; //✅
    int brr[2][3] = {{1,2,3},{4,5,6}}; //✅ // Thats why 2D array are array of arrays.
    int crr[2][3] = {1,2,3,4,5,6}; //✅
    int drr[][4] = {2,4,6,8,10,12}; // Total elemnt must be in ✨multiple of 4, But wait 👀 You gave only 6 elements, not 8. ✨✨So remaining elements are automatically initialized to 0.
    // int err[4][] = {1,2,3,4,5,6,7,8}; ❌

    // Input/access/print: 
    int m,n;
    cout << "Enter no. of rows: ";
    cin >> m;
    cout << "Enter no. of columns: ";
    cin >> n;

    int matrix[m][n];
    cout << "Enter elemnts in matrix: ";
    for(int i=0; i<m; i++){
        for(int j=0; j<n; j++){
            cin >> matrix[i][j]; 
        }
    }
    for(int i=0; i<m; i++){ // Here m is no. of rows where i denotes row index
        for(int j=0; j<n; j++){ // Here n is no. of columns where j denotes column index
            cout << matrix[i][j] << " ";
        }
        cout << endl;
    }
    

}