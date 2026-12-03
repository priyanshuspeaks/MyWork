// INput a string of lenghth greayter than 5 and reverse the subtracting from position 2 to 5 using inbuild functions.
#include<iostream>
using namespace std;
int main(){
    string str = "Priyanshu";
    reverse(str.begin()+1,str.begin()+5);
    cout << str <<endl;
}