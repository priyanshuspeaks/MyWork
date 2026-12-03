#include<iostream>
using namespace std;
int main(){
    int r1,c1;
    cout << "Enter no. of rows in 1st matrix : ";
    cin >> r1;
    cout << "Enter no. of column in 1st matrix : ";
    cin >> c1;
    int r2,c2;
    cout << "Enter no. of rows in 1st matrix : ";
    cin >> r2;
    cout << "Enter no. of column in 1st matrix : ";
    cin >> c2;

    if(r1!=r2 || c1!=c2){
        cout << "Invalid input - Matrix addition not possible";
    }
    int mat1[r1][c1], mat2[r2][c2], mat[r1][c1];
    
    cout<<"Enter elements in 1st matrix : " << endl;
    for(int i=0; i<r1; i++){
        for(int j=0; j<c1; j++){
            cin >> mat1[i][j];
        }
    }
    cout<<"Enter elements in 2nd matrix : " << endl;
    for(int i=0; i<r2; i++){
        for(int j=0; j<c2; j++){
             cin >> mat2[i][j];
        }
    }
    for(int i=0; i<r1; i++){
        for(int j=0; j<c1; j++){
            mat[i][j] = mat1[i][j] + mat2[i][j];
            cout << mat[i][j] << " ";
        }
        cout << endl;
    }
}