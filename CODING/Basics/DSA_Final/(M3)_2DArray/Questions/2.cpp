// Matrix Multiplication
#include<iostream>
using namespace std;
int main(){
    int m1,n1;
    cout << "Enter no. of rows of 1st matrix: ";
    cin >> m1;
    cout << "Enter no. of columns of 1st matrix: ";
    cin >> n1;
    vector<vector<int>>matrix1(m1,vector<int>(n1));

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
    vector<vector<int>>matrix2(m2,vector<int>(n2));

    if(n1!=m2){
        cout << "Invalid value - Columns of 1st matrix must be equal to rows of 2nd matrix";
        return 0;
    }

    cout << "Enter elements in 2nd matrix: ";
    for(int i=0; i<m2; i++){ 
        for(int j=0; j<n2; j++){
            cin >> matrix2[i][j];
        }
    }

    cout << "Product of matrix is: " << endl;

    vector<vector<int>>result(m1,vector<int>(n2));
    
    for(int i=0; i<m1; i++){
        for(int j=0; j<n2; j++){
            int sum =0;
            for(int k=0; k<n1; k++){
                sum += matrix1[i][k] * matrix2[k][j];
            }
            // cout << matrix1[i][j] + matrix2[i][j] << " ";
            result[i][j] = sum;
        }
    }
}