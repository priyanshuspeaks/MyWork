#include<iostream>
using namespace std;

int main(){
    int r,c;
    cout << "Enter number of elements in row : ";
    cin >> r;
    cout << "Enter number of elements in column : ";\
    cin >> c;
    int arr[r][c];
    cout << "Enter elments in matrix : " << endl;
    for(int i=0; i<r; i++){
        for(int j=0; j<c; j++){
            cin >>arr[i][j];
        }
    }
    int mx = INT_MIN;
    for(int i=0; i<r; i++){
        for(int j=0; j<c; j++){
            mx = max(mx,arr[i][j]);
        }
    }
    int smax = INT_MIN;
    for(int i=0; i<r; i++){
        for(int j=0; j<c; j++){
            if(arr[i][j]!=mx) smax = max(smax,arr[i][j]);
        }
    }

    cout << "2ND max element in the matrix is : " << smax;
}