// Transpose of a matrix
// It is column wise printing
// i and j switch
#include<iostream>
using namespace std;
int main(){
    int m,n;
    cout << "Enter no. of rows: ";
    cin >> m;
    cout << "Enter no. of columns: ";
    cin >> n;
    int matrix[m][n];

    cout << "Enter elemnts in matrix: " << endl;

    for(int i=0; i<m; i++){
        for(int j=0; j<n; j++){
            cin >> matrix[i][j];
        }
    }

    cout << "Transpose of matrix is: " << endl;

    // // Directly print method
    // for(int j=0; j<n; j++){
    //     for(int i=0; i<m; i++){
    //         cout << matrix[i][j] << " "; // matirx whi rhega bus m usko column wise print kr rha hu
    //     cout << endl;
    // }

    int tran[n][m];

    for(int i=0; i<n; i++){
        for(int j=0; j<m; j++){
            tran[i][j] = matrix[j][i];
            cout << tran[i][j] << " ";
        }
        cout << endl;
    }
}