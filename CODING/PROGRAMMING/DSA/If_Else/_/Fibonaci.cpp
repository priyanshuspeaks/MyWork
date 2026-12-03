#include<iostream>
using namespace std;
int main(){
    int n;
    cout << "Enter nth term no. of the series : ";
    cin >> n;
    int before =0, after = 1;
    cout << before << " " << after << " ";
    
    for(int i=1; i<=n-2; i++){
        int store = after; // here we are storing the previous value of after so that we can put it in the before for next loop round
        after = before + after;
        cout << after << " " ;
        before = store; // ⭐️after 1 loop completed : after become NextAfter and before become Previousafter
    }
}