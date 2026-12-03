// 1 2 3
// 4 5 6
// 7 8 9
#include<iostream>
using namespace std;
int main(){
    int r;
    cout << "Enter the number of rows: ";
    cin >> r;

    int mat[r][r];

    cout << "Enter elements in matrix : " << endl;
    for(int i=0; i<r; i++){
        for(int j=0; j<r; j++){
            cin >> mat[i][j];
        }
    }

    int sumd1 =0;
    int sumd2 =0;
    
    for(int i=0; i<r; i++){
        for(int j=0; j<r; j++){
            if(i==j) sumd1 += mat[i][j];
            if(i+j==r-1) sumd2 += mat[i][j];
        }
    }
    cout << sumd1 << endl;
    cout << sumd2 << endl;
    if(sumd1 > sumd2) cout << "Difference is : " << sumd1 - sumd2;
    else  cout << "Difference is : " << sumd2 - sumd1;

}