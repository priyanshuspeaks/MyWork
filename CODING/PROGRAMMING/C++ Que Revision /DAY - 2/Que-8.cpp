#include<iostream>
using namespace std;
int main(){
    int r,c;
    cout << "Enter number of rows of matrix : ";
    cin >> r;
    cout << "Enter number of columns of matrix : ";
    cin >> c;
    
    int mat[r][c];
    
    cout << "Enter element in matrix : ";
    for(int i=0; i<r; i++){
        for(int j=0; j<c; j++){
            cin >> mat[i][j];
        }
    }
    int search;
    cout << " Enter searching elements : ";
    cin >> search;
    
    for(int i=0; i<r; i++){
        for(int j=0; j<c; j++){
            if(mat[i][j]==search){
                cout << "Element found";
                return 0;
            }
        }
    }
    
    cout << "Element not found";
}