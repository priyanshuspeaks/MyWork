// 1 2 3 4 5
//   2 3 4 5
//     3 4 5
//       4 5
//         5


#include<iostream>
using namespace std;
int main(){
    int n;
    cout << "Enter no. of rows : ";
    cin >> n;
    for(int i =1; i<=n; i++){
        for(int k=1; k<=i-1; k++){
            cout << " ";
        }
        for(int j=i; j<=n; j++){
            cout << j;
        }
        cout << endl;
    }

}