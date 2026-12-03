// ⭐️⭐️ we use - int x = stoi(str); when string str = "83282747...anything" and want to convert that into integer
// stoi - string to integer
#include<iostream>
using namespace std;
int main(){
    string str = "92989451";
    int x = stoi(str);
    cout << x << endl;
    cout << x + 2 << endl;
}