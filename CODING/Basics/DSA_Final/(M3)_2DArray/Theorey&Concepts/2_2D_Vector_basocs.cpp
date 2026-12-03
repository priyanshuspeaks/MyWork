// Array have fixed size v/s vector have variable size.
// We can increase number of rows in vector.
// And we can also increase of decrease column size. Means Vector can have variable columns as well
// Eg; 1st row have 3 column, 2nd row have 5 column, 3rd row have 8 etc... in the same vector
// bcoz: 2D vector is vector of vectors, and vector have variable size so it can expand its row as well as column.

// ⭐️⭐️ Very Imp..
// A 2D vector is not fully contiguous in memory.
// Each inner vector stores its elements contiguously,but different rows may be stored in different memory locations.

// 2D vector memory concepts is given at the bottom of the code..

#include<iostream>
#include<vector>
using namespace std;
int main(){
    // 1D:
    // vector<int>v(n) -> v vector of int with size n
    // vector<int>v(n,x) -> It means n size in which at each index x is present

    // 2D vector
    vector<vector<int>>vec1;
   
    vector<vector<int>>vec2(5,vector<int>(3)); // 2D vector with size of rows and column are 5 and 3 resp.
    int m = vec2.size(); // size of rows of vec2
    int n = vec2[0].size(); // size of columns of vec2

    cout << m << endl << n << endl;

    // 🔥🔥 push_back and pop_back in 2D vector (Vector with variable column size):

    vector<int>v1; // {1,2,3}
    v1.push_back(1);
    v1.push_back(2);
    v1.push_back(3);


    vector<int>v2; // {4,5}
    v2.push_back(4);
    v2.push_back(5);

    vector<int>v3; // {6,7,8,9,10}
    v3.push_back(6);
    v3.push_back(7);
    v3.push_back(8);
    v3.push_back(9);
    v3.push_back(10);

    // 👉 using push_back inserting vector at each row
    vector<vector<int>>v; // {{1,2,3},{4,5},{6,7,8,9,10}}
    v.push_back(v1);
    v.push_back(v2);
    v.push_back(v3);

    // Accessing a particular element:
    cout << v[0][1] << endl;
    cout << v[2][3] << endl;
    cout << v[1][2] << endl; // ❌Invalid - bcz out of bound // 🔥 Then Why Is It Printing 0? Because vector’s operator[] does NOT perform bounds checking.
    cout << v[1].at(2); // (also Invalid) It's safe to use bcoz it checks the bound and will throw an exception like: out_of_range

    // 👉 using pop_back removing vector from back (in row):
    // Before -> {{1,2,3},{4,5},{6,7,8,9,10}}
    v.pop_back(); // Now vector v -> // {{1,2,3},{4,5}}
    v.pop_back(); // Now vector v -> // {{1,2,3}}
}


/*
    🔥 2D VECTOR MEMORY CONCEPT (Complete Revision)

    👉 vector<vector<int>> is a "vector of vectors"

    ==============================
    BASIC STRUCTURE
    ==============================

    1. vector<vector<int>> means: vector of vectors.
    2. Outer vector stores inner vector objects contiguously.
    3. Each inner vector stores its elements in a separate memory block (heap).
    4. Elements inside ONE row are contiguous.
    5. Different rows are NOT guaranteed to be contiguous.
    6. So overall 2D vector is NOT fully contiguous in memory.

    ==============================
    MEMORY ADDRESS UNDERSTANDING
    ==============================

    🔹 &v[i]
        - Gives address of each row object.
        - These row objects are stored contiguously
          because outer vector stores vector<int> objects contiguously.

    🔹 v[i].data()
    - Returns int* (pointer to first element of that row).
    - Gives address of actual row data (integer array).
    - Points to the beginning of the internal contiguous array.
    - Each row has its own separate heap memory block. (These are separate heap allocations.)
    - so They are NOT guaranteed to be near each other.

    🔹 &v[i][j]
        - Gives address of individual element.

        Inside a single row:
            Elements ARE contiguous.

        Across different rows:
            Elements are NOT contiguous.

    ==============================
    VISUAL MEMORY IDEA
    ==============================

            Outer Vector (contiguous)
            --------------------------
            | row0 | row1 | row2 |
            --------------------------
                ↓       ↓       ↓
              Heap0   Heap1   Heap2
             [1 2 3]  [4 5]  [6 7 8 9]

        Each row has its own memory block.

    ==============================
    COMPARISON WITH 2D ARRAY
    ==============================

    🔹 2D Array:
        - Stores everything in one continuous memory block.
        - Fully contiguous in memory.

    🔹 2D Vector:
        - Row-wise contiguous only.
        - Rows stored separately.

    ==============================
    FINAL SUMMARY
    ==============================

    ✔ 2D Array  → Fully contiguous
    ✔ 2D Vector → Each row contiguous, but rows separate
    ✔ vector<vector<int>> allows jagged rows
    ✔ More flexible but slightly less cache-friendly
*/