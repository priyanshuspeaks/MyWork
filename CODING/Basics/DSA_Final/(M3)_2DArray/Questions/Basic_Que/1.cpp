// Program to store roll number and marks of 4 students side by side in a matrix
#include<iostream>
using namespace std;
int main(){
    int matrix[4][2];
    cout << "Enter roll no and marks of 4 students: ";
    for(int i=0; i<4; i++){
        for(int j=0; j<2; j++){
            cin >> matrix[i][j];
        }
    }
    for(int i=0; i<4; i++){
        for(int j=0; j<2; j++){
            cout << matrix[i][j] << " ";
        }
        cout << endl;
    }

}