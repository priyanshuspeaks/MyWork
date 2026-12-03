#include<iostream>
using namespace std;
int main(){
    int n;
    
    cin >> n;
    // 0 1 1 2 3 5 8 13
    int first =0;
    int second = 1;
    if(n==0){
        cout << 0;
        return 0;
    }
    if(n==1){
        cout <<1;
        return 0;
    }
    cout << first << " " << second;

        for(int i=1; i<n-1; i++){
        int target = first + second;
        first = second;
        second = target;
        cout << " " << target;
        // target = target + second;
        // second = 
        }
    
}
