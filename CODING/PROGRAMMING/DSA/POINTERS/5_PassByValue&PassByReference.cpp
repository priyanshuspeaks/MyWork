// Swap two Numbers
#include<iostream>
using namespace std;
void swap(int* p, int* q){
    int temp = *p;
    *p = *q;
    *q = temp;
}
int main(){
    int a,b;
    cout << "Enter two No. : ";
    cin >> a >> b;
    swap(&a,&b); // Pass by Reference
    cout << "a : " << a;
    cout << endl;
    cout << "b : " << b;
}