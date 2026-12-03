#include<iostream>
using namespace std;
int main(){
    int r,c;
    cout << "Enter number of elements in row : ";
    cin >> r;
    cout << "Enter number of elements in column : ";\
    cin >> c;
    int mat[r][c];
    cout << "Enter elments in matrix : " << endl;
    for(int i=0; i<r; i++){
        for(int j=0; j<c; j++){
            cin >> mat[i][j];
        }
    }

    cout << "Given matrix is : " << endl;
    for(int i=0; i<r; i++){
        for(int j=0; j<c; j++){
            cout << mat[i][j] << " ";
        }
        cout << endl;
    }

    cout << "Transpose of the matrix is : " << endl;
    for(int j=0; j<c; j++){
        for(int i=0; i<r; i++){
            cout << mat[i][j] << " ";
        }
        cout << endl;
    }
}