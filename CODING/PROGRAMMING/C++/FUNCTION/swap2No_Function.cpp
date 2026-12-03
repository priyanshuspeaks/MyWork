// This method is not valid in C Language
// ⭐️⭐️Here in swap funcn we just need to do is that swap(int& a, int& b) instead of swap(int a, int b)
// ⭐️⭐️This do is that ke swap mai a and b ke values bhejne k bajai a and b dabba he pass ho jata. so changes reflect

#include<iostream>
using namespace std;

void swap(int& a, int& b){
    int temp = a;
    a = b;
    b = temp;
}
int main(){
    int a,b;
    cout << "Enter 1st number : ";
    cin >> a;
    cout << "Enter 2nd number : ";
    cin >> b;

    swap(a,b);

    cout << "After swapping : " << endl;
    cout << "a : " << a << endl;
    cout << "b : " << b << endl;
    
}