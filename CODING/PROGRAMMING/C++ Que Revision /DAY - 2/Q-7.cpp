#include<iostream>
using namespace std;
int main(){
    int r1,c1, r2,c2;
    cout << "Enter number of rows of 1st matrix : ";
    cin >> r1;
    cout << "Enter number of columns of 1st matrix : ";
    cin >> c1;
    cout << "Enter number of rows in 2nd matrix : ";
    cin >> r2;
    cout << "Enter number of columns of 2nd matrix: ";
    cin >> c2;
    int mat1[r1][c1] , mat2[r2][c2], sum[r1][c1];
    if(r1!=r2 || c1!=c2) {
        cout << "Addition not possible";
        return 0;
    }
    cout << "Enter element in 1st matrix : ";
    for(int i=0; i<r1; i++){
        for(int j=0; j<c1; j++){
            cin >> mat1[i][j];
        }
    }
    cout << "Enter element in 2nd matrix : ";
    for(int i=0; i<r1; i++){
        for(int j=0; j<c1; j++){
            cin >> mat2[i][j];
        }
    }
    cout << "Resultant matrix is : ";
    for(int i=0; i<r1; i++){
            for(int j=0; j<c1; j++){
                sum[i][j] = mat1[i][j] + mat2[i][j];
                cout << sum[i][j] << " ";
            }
            cout << endl;
        }
}