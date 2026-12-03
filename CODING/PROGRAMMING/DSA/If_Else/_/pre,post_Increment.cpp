#include<iostream>
using namespace std;
int main(){
    int num = 0;
    int sum = num++;
    cout << sum << endl;
    sum = ++num;
    cout << sum << endl;

    int x = 3>2;
    cout << x <<endl;
    //⭐️⭐️
    int y = 3>2>1;
    cout << y << endl;
    int z = 5>2-2*4;
    cout << z;
}