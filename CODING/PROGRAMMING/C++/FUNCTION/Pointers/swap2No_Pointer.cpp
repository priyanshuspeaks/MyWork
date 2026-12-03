#include<iostream>
using namespace std;

void swap(int* x, int* y){ // &a and &b are passed as arguments
    // a and b ka address store krne k liye pointer wale dabbe chaiye na thats why - int* x, int* y
    // Here x and y are pointers to the addresses of a and b
    int temp = *x;
    *x = *y;
    *y = temp;
}
int main(){
    int a;
    cout << "Enter 1st number : ";
    cin >> a;
    int b;
    cout << "Enter 2nd number : ";
    cin >> b; 

    swap(&a,&b); // Passing addresses of a and b to the function is known as Pass by reference / call by reference.

    // Print the swapped values
    cout << "After swapping: " << endl;
    cout << "1st number: " << a << endl;
    cout << "2nd number: " << b << endl;
}