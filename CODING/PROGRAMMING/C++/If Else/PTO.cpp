//Predict the output
#include<iostream>
using namespace std;
int main(){
    int x=3,y,z;
    y = x = 10; 
//⭐️NOTE : jab everything equal k operator m ho to RIGHT to LEFT operation hota h. so yha pe sabse pehle x=10 hoga then y=10 hoga.
    z = x < 10;
// ⭐️NOTE : since x=10 h to x<10 false hoga so z=0 hoga where 0 means false.
    cout << x << " " << y << " " << z;
}