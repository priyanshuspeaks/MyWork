// 🔥🔥Passing 2D array and 2D vector to function

#include<iostream>
using namespace std;

void change1D(int arr[]){
    arr[0] = 100;
}

void change2D(int matrix[][3]){
    matrix[0][0] = 99;
}

void change2Dvector(vector<vector<int>>&v){
    v[0][0] = 500;
    cout << "Size of v vector is : " << v.size() << endl;
}
int main(){
    // 👉 1D array
    // ⭐️We can pass an array as argument to function and we dont't have to mention the array size in the parameter of function.
    int arr[] = {1,2,3,4,5,6};
    cout << arr[0] << endl;
    change1D(arr); 
    cout << arr[0] << endl; 

    // 👉 2D array:
    // ⭐️⭐️When passing a 2D array to function as argument, you must specify the number of columns. Row size is optional.
    // Reason:
    // When passing to function, it decays into: pointer to array of 3 ints (acc to example)
    // Because compiler needs to know column size to calculate:
    // matrix[i][j] address = base + (i * column_size + j) . As 2D array are stored in liner memory array after array acc to rows. Without column size, it cannot compute offset.

    int matrix[][3] = {{1,2,3},{4,5,6},{7,8,9}};
    cout << matrix[0][0] << endl;
    change2D(matrix);
    cout << matrix[0][0] << endl;

    // 👉 2D Vector:
    // ⭐️⭐️When passing 2D vector (or 1D vector) to a function we don't need to mention any size and can able to access its size inside the function itself.
    vector<vector<int>>v = {{1,2,3},{4,5},{6,7,8,9,10}};
    cout << v[0][0] << endl;
    change2Dvector(v);
    cout << v[0][0] << endl;

}