#include<iostream>
using namespace std;
int main(){
    string str = "Raghav Garg";
    cout << str[0] << endl; //Excessing
    cout << str << endl;
    str[0] = 'M';
    str[2] = 'd';
    cout << str << endl;
}