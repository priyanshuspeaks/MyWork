// Addition of two matrix
#include<iostream>
using namespace std;
int main(){
    int m1,n1;
    cout << "Enter no. of rows of 1st matrix: ";
    cin >> m1;
    cout << "Enter no. of columns of 1st matrix: ";
    cin >> n1;
    int matrix1[m1][n1];

    cout << "Enter elements in 1st matrix: ";
    for(int i=0; i<m1; i++){
        for(int j=0; j<n1; j++){
            cin >> matrix1[i][j];
        }
    }

    int m2,n2;
    cout << "Enter no. of rows of 2nd matrix: ";
    cin >> m2;
    cout << "Enter no. of columns of 2nd matrix: ";
    cin >> n2;
    int matrix2[m2][n2];

    if(m1!=m2 && n1!=n2){
        cout << "Invalid value - Both matrix rows and column should match";
        return 0;
    }

    cout << "Enter elements in 2nd matrix: ";
    for(int i=0; i<m2; i++){ 
        for(int j=0; j<n2; j++){
            cin >> matrix2[i][j];
        }
    }

    cout << "Sum of matrix is: " << endl;

    for(int i=0; i<m1; i++){
        for(int j=0; j<n1; j++){
            cout << matrix1[i][j] + matrix2[i][j] << " ";
        }
        cout << endl;
    }
}