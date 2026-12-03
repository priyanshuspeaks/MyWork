// Pascal triangle
// LC -118
 
#include<iostream>
#include<vector>
using namespace std;
    // 👉M#1
    vector<vector<int>> generate1(int numRows) {
        vector<vector<int>>result;
        
        for(int i=0; i<numRows; i++){
            vector<int>pass(i+1,1);
            for(int j=1; j<i; j++){
                pass[j]= result[i-1][j-1] + result[i-1][j];
            }
            result.push_back(pass);
        }
        return result;
    }

    // 👉M#2
        vector<vector<int>> generate(int numRows) {
        vector<vector<int>> result;

        // First Making complete vector by passing vector at each row with each vector with required column size
        for(int i=1; i<=numRows; i++){
            vector<int>pass(i);
            result.push_back(pass);
        }

        // Filling result vector

        for (int i = 0; i < numRows; i++) {
            for (int j = 0; j <= i; j++) {
                if (j == 0 || j == i) {
                    result[i][j] = 1;
                } else {
                    result[i][j] = result[i - 1][j - 1] + result[i - 1][j];
                }
            }
        }
        return result;
    }
int main(){
    cout << "Enter no. of rows: ";
    int row;
    cin >> row;
    vector<vector<int>>v = generate1(row);

    // print
    for(int i=0; i<v.size(); i++){
        for(int j=0; j<v[i].size(); j++){
            cout << v[i][j] << " ";
        }
        cout << endl;
    }
}