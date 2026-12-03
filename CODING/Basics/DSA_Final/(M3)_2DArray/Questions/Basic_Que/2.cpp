// max and second max element in matrix
#include<iostream>
using namespace std;
int main(){
    int m,n;
    cout << "Enter no. of rows: ";
    cin >> m;
    cout << "Enter no. of columns: ";
    cin >> n;
    int matrix[m][n];

    int max = INT_MIN;
    for(int i=0; i<m; i++){
        for(int j=0; j<n; j++){
            cin >> matrix[i][j];
            if(max<matrix[i][j]) max = matrix[i][j];
        }
    }
    int smax = INT_MIN;
     for(int i=0; i<m; i++){
        for(int j=0; j<n; j++){
            if(smax<matrix[i][j] && matrix[i][j]!=max) smax = matrix[i][j];
        }
    }
    cout << "Max element is " << max;
    cout << endl;
    cout << "Second max elemnt is " << smax;
}