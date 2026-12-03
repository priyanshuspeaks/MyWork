// Spiral Matrix
#include <iostream>
#include <vector>
using namespace std;

int main() {
    int m, n;
    cout << "Enter no. of rows of matrix: ";
    cin >> m;
    cout << "Enter no. of columns of matrix: ";
    cin >> n;

    vector<vector<int>> v(m, vector<int>(n));

    cout << "Enter elements in matrix: ";
    for(int i = 0; i < m; i++){
        for(int j = 0; j < n; j++){
            cin >> v[i][j];
        }
    }

    int minr = 0;
    int minc = 0;
    int maxr = m - 1;
    int maxc = n - 1;

    while(minr <= maxr && minc <= maxc){

        // Left → Right
        for(int i = minc; i <= maxc; i++){
            cout << v[minr][i] << " ";
        }
        minr++;

        // Top → Bottom
        for(int i = minr; i <= maxr; i++){
            cout << v[i][maxc] << " ";
        }
        maxc--;

        // Right → Left (only if rows still valid)
        if(minr <= maxr){
            for(int i = maxc; i >= minc; i--){
                cout << v[maxr][i] << " ";
            }
            maxr--;
        }

        // Bottom → Top (only if columns still valid)
        if(minc <= maxc){
            for(int i = maxr; i >= minr; i--){
                cout << v[i][minc] << " ";
            }
            minc++;
        }
    }

    return 0;
}