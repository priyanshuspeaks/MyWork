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
    int sum =0;
    for(int i=0; i<r; i++){
        for(int j=0; j<c; j++){
            cin >>arr[i][j];
            sum += arr[i][j];
        }
    }

    cout << "Sum of all elements of the matix is : " << sum;
}