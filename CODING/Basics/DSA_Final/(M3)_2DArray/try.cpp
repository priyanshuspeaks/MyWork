/*
    SIMPLE 2D VECTOR MEMORY CONCEPT

    1. vector<vector<int>> means: vector of vectors.
    2. Outer vector stores inner vector objects contiguously.
    3. Each inner vector stores its elements in a separate memory block.
    4. Elements inside the same row are contiguous.
    5. Different rows are NOT guaranteed to be contiguous.

    So:
    - 2D array  = fully contiguous
    - 2D vector = row-wise contiguous only
*/

#include <iostream>
#include <vector>
using namespace std;

int main() {

    // Creating a jagged 2D vector
    vector<vector<int>> v = {
        {1,2,3},
        {4,5},
        {6,7,8,9}
    };

    cout << "===== OUTER VECTOR (Row Objects) =====\n";

    /*
        &v[i] gives address of each row object.
        These row objects are stored contiguously.
    */
    for(int i = 0; i < v.size(); i++){
        cout << "&v[" << i << "] = " << &v[i] << endl;
    }

    cout << "\n===== INNER VECTOR DATA BLOCKS =====\n";

    /*
        v[i].data() gives address of actual row data.
        Each row has its own separate memory block.
    */
    for(int i = 0; i < v.size(); i++){
        cout << "v[" << i << "].data() = " << v[i].data() << endl;
    }

    cout << "\n===== ELEMENT ADDRESSES =====\n";

    /*
        Elements inside the same row are contiguous.
        Elements of different rows are NOT contiguous.
    */
    for(int i = 0; i < v.size(); i++){
        for(int j = 0; j < v[i].size(); j++){
            cout << "&v[" << i << "][" << j << "] = "
                 << &v[i][j] << endl;
        }
        cout << endl;
    }

    cout << "\n===== COMPARISON WITH 2D ARRAY =====\n";

    /*
        2D array stores everything in one continuous memory block.
    */

    int arr[3][3] = {
        {1,2,3},
        {4,5,6},
        {7,8,9}
    };

    for(int i = 0; i < 3; i++){
        for(int j = 0; j < 3; j++){
            cout << "&arr[" << i << "][" << j << "] = "
                 << &arr[i][j] << endl;
        }
        cout << endl;
    }

    /*
        SUMMARY:
        - 2D array  = fully contiguous
        - 2D vector = each row separate (row-wise contiguous only)
    */

    return 0;
}