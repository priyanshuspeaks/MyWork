// Swap two Numbers
#include<iostream>
using namespace std;
void swap(int &a, int&b){ // Pass by Reference : Dont need to find the reason (illogical concept)
    int temp = a;
    a = b;
    b = temp;
}
int main(){
    int a,b;
    cout << "Enter two No. : ";
    cin >> a >> b;
    swap(a,b); 
    cout << "a : " << a;
    cout << endl;
    cout << "b : " << b;
}