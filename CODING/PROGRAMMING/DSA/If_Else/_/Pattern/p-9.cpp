// for n=5
// *         * 
// * *       * * 
// * * *     * * * 
// * * * *   * * * * 
// * * * * * * * * * * 
// * * * *   * * * * 
// * * *     * * * 
// * *       * * 
// *         *

#include<iostream>
using namespace std;
int main(){
    int n;
    cout << "Enter no. of rows : ";
    cin >> n;
    for(int i=1; i<=n; i++){
        for(int j=1; j<=i; j++){
            cout << "* ";
        }
        for(int j=1; j<=2*n-2*i; j++){ // 1st m mtlbm i=1 row m mujhe 8 spaces chaiye so j= to j=8 chlega and mere 8 spaces print ho jayenge
            cout << " ";
        }
        for(int k=1; k<=i; k++){
            cout << "* ";
        }
        cout << endl;
    }

    for(int i=1; i<=n-1; i++){
        for(int j=1; j<=n-i; j++){
            cout << "* ";
        }
        for(int k=1; k<=2*i; k++){
            cout << " ";
        }
        for(int j=1; j<=n-i; j++){
            cout << "* ";
        }
        cout << endl;
    }
}