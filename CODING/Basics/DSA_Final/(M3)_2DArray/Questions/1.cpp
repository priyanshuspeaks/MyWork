// Rotate a matrix by 90 degree 
// LC
#include<iostream>
#include<vector>
#include<algorithm>
using namespace std;

    void rotate(vector<vector<int>>& matrix) {
        int n = matrix.size();

        for(int i=0; i<n; i++){
            for(int j=i+1; j<n; j++){
                // swap(matrix[i][j],matrix[j][n-1-i]);
                swap(matrix[i][j],matrix[j][i]);
            }
        }
    
    // M#1: column swapping:
    //      for(int i=0; i<n/2; i++){
    //         for(int j=0; j<n; j++){
    //             swap(matrix[j][i],matrix[j][n-1-i]);
    //         }
    //     }
    // }

    // M#2: Revese each row
    for(int i=0; i<n; i++){
            // Reverse a 1-D array code (as i treat each row as 1D array bcoz i have to reverse each row)
            int start =0;
            int end = n-1;
            while(start<end){
                swap(matrix[i][start],matrix[i][end]);
                start++;
                end--;
            }
        }
    
    // 1 2 3    1 4 7
    // 4 5 6 -> 2 5 8
    // 7 8 9    3 6 9

    // (0,0) -> (0,2)
    // (1,0) -> (1,2)
    // (2,0) -> (2,2)

}

int main(){
    int n;
    cout << "Enter rows/columns of sq. matrix : ";
    cin >> n;
    vector<vector<int>>matrix(n,vector<int>(n));

    cout << "Enter elemnts in sq matrix: ";
    for(int i=0; i<n; i++){
        for(int j=0; j<n; j++){
            cin >> matrix[i][j];
        }
    }

    rotate(matrix);

    cout << "Matrix rotated by 90degree is " << endl;
    
    for(int i=0; i<n; i++){
        for(int j=0; j<n; j++){
            cout <<  matrix[i][j] << " ";
        }
        cout << endl;
    }
}