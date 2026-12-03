#include<iostream> 
#include<math.h>
using namespace std;
int main(){
    int n;
    cin >> n;
    int store;
    for(int i=1; i<n; i++){
        if(n%i==0) store =i;
    }
    cout << store;

}