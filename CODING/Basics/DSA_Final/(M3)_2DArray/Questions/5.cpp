#include<iostream>
#include<vector>
using namespace std;

bool searchMatrix(vector<vector<int>>& matrix, int target) {
        int m = matrix.size();
        int n = matrix[0].size();

        // 🔥 Why Top-Right Works??
        // At top-right position (0, n-1):
	    // •	Everything left is smaller (row sorted)
	    // •	Everything down is bigger (column sorted)
        // So when you compare:
        // If target < current, Move left → safely eliminate entire column.
        // If target > current, Move down → safely eliminate entire row.
        // Every move removes a full row or column with certainty. That’s the key.
        
        // why not Top-left?
        // bcoz left,right,down,up sare possibility aa jayenge.

        int i = 0; // isko badhana h in the loop
        int j = n-1; // isko ghatana h
        while(i<m && j>=0){
            if(target==matrix[i][j]) return true;
            else if(target<matrix[i][j]) j--; // go 
            else i++;
        }
        return false;
    }

int main(){
    int m,n;
    cout << "Enter rows of matrix: ";
    cin >> m;
    cout << "Enter columns of matrix: ";
    cin >> n;

    vector<vector<int>>v(m,vector<int>(n));

    for(int i=0; i<m; i++){
        for(int j=0; j<n; j++){
            cin >> v[i][j];
        }
    }

    cout << "Enter target elemnt to find: ";
    int target;
    cin >> target;

    if(searchMatrix(v, target))
    cout << "true";
    else
    cout << "false";
}