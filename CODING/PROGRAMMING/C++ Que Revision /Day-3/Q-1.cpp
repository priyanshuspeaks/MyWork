#include<iostream>
using namespace std;
void swaping(int* x, int* y){
    int temp = *x;
    *x = *y;
    *y = temp;
}
int main(){
    int n1,n2;
    cout << "Enter 1st number , n1 : ";
    cin >> n1;
    cout << "Enter 2nd number, n2 : ";
    cin >> n2;

    swaping(&n1,&n2);
    cout << "n1 is : " << n1 << endl;
    cout << "n2 is : " << n2;
}