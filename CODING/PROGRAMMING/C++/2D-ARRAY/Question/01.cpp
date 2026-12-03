#include<iostream>
using namespace std;
int main(){
    int r;
    cout << "Enter no. of rows : ";
    cin >> r;
    int c;
    cout << "Enetr no. of columns : ";
    cin >> c;
    int mat[r][c];
    for(int i=0; i<r; i++){
        for(int j=0; j<c; j++){
            mat[i][j] = 10;
        }
    }
    // print :
    for(int i=0; i<r; i++){
        for(int j=0; j<c; j++){
            cout << mat[i][j] << " ";
        }
        cout << endl;
    }
}