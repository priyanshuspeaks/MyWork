/*
🔥 Understanding: vector<vector<int>> v(m, vector<int>(n))

vector<int>(n)
→ Creates vector of size n
→ Allocates memory for n integers
→ Initializes all elements to 0 (default for int)
Example: vector<int>(4) → [0,0,0,0]

vector<vector<int>> v(m, vector<int>(n));
→ Outer vector size = m (rows)
→ Each element of outer vector = vector<int>(n)
→ So: m rows, n columns, all values initialized to 0

Structure:
0 0 0 ...  (n times)
0 0 0 ...
(m rows total)

Important:
vector<T> v(size, value);
Second argument must be of type T.
Here T = vector<int>, so second argument must be vector<int>(n), NOT n ❌ (because n is int, not vector<int>)

If we write:
vector<vector<int>> v(3, vector<int>(4,7));
→ 3 rows, 4 columns, all values = 7
7 7 7 7
7 7 7 7
7 7 7 7

Summary:
✔ vector<int>(n) sets size + allocates + initializes
✔ vector<vector<int>> v(m, vector<int>(n)) creates full m×n matrix
*/

#include<iostream>
#include<vector>
using namespace std;
int main(){
    vector<vector<int>>v(3,vector<int>(4));
    // 🔥 What vector<int>(n) Actually Does:
    // 1️⃣ Creates a vector of size n
    // 2️⃣ Initializes all n elements to 0 (default value for int)

    // Constant column vector
    vector<vector<int>>v1(4,vector<int>(5,2)); // Initialises all elemnts to 2
    // print
    for(int i=0; i<4; i++){
        for(int j=0; j<5; j++){
            cout << v1[i][j] << " ";
        }
        cout << endl;
    }
    int m1 = v1.size(); // vector row size
    int n1 = v1[0].size(); // or v1[1] or v[2]..  // vector column size

    // Variable column vector
    vector<vector<int>> v2 = {{1,2,3},{4,5},{6,7,8,9,10}};
    int m2= v2.size();
    // column size varies for c0 -> v2[0].size(), c1 -> v1[0].size() ..

}