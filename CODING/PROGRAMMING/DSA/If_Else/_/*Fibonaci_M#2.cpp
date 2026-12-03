#include<iostream>
using namespace std;
int main(){
    int n;
    cout << "Enter nth term no. of the series : ";
    cin >> n;
    int first =0, second = 1;
    if(n==1){
        cout << "0";
        return 0;
    }
    if(n==2){
        cout << "1";
        return 0;
    }
    cout << first << " " << second << " ";

    int current;
    for(int i=1; i<=n-2; i++){
        current = first + second;
        cout << current << " ";
        first = second;
        second = current; 
    }
    cout << endl << n << "th " << "febonaci No. is : " << current;
}