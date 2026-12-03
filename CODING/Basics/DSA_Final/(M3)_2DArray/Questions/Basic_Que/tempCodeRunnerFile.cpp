// WAP to print the matrix in wave form
// 1 2 3 
// 4 5 6 
// 7 8 9
// wave patter 1st - 1 2 3 6 5 4 7 8 9
// wave pattern 2nd - 7 8 9 6 5 4 1 2 3
// wave patternh 3rd - 1 4 7 8 5 2 3 6 9
#include<iostream>
#include<vector>
#include<algorithm>
using namespace std;
int main(){
    
    int m,n;
    cout << "Enter no. of rows of matrix: ";
    cin >> m;
    cout << "Enter no. of columns of matrix: ";
    cin >> n;

    vector<vector<int>>v(m,vector<int>(n));

    cout << "Enter elements in matrix: ";
    for(int i=0; i<m; i++){
        for(int j=0; j<n; j++){
            cin >> v[i][j];
        }
    }
    // wave pattern 1
    for(int i=0; i<m; i++){
        for(int j=0; j<n; j++){
        if(i%2!=0) cout << v[i][n-1-j] << " ";
        else cout << v[i][j] << " ";
        }
    }

    cout << endl << endl;

    // wave pattern 2
    for(int i=m-1; i>=0; i--){
        for(int j=0; j<n; j++){
        if(i%2!=0) cout << v[i][n-1-j] << " ";
        else cout << v[i][j] << " ";
        }
    }

    cout << endl << endl;
    
    // wave pattern 3
    for(int i=0; i<m; i++){
        for(int j=0; j<n; j++){
        if(i%2!=0) cout << v[n-1-j][i] << " ";
        else cout << v[j][i] << " ";
        }
    }
}