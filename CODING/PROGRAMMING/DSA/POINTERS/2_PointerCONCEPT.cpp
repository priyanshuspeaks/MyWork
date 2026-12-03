#include<iostream>
using namespace std;
int main(){
    //NOTE:
    //⭐️ 1. Datatypes for eg : int,float,bool,char,long long, double. Similarly char* , int* , etc.. are also datatypes
    //⭐️ 2. int dabbe ka agar address store krna h to int* he use krna hoga.
    //⭐️ 3. int* x == int *x
    //⭐️ 4. int* p = a -> invalid : u cant store integer value in pointer
    //⭐️ 5 -:
    int a,b;
    // int* p1=&a, p2=&b; ❌ 
    int* p1,p2; // == int* p1, int p2; It can also be written as : int *p1, *p2;
    // Here p1 is an int pointer (i.e p1 is address store krne wala variable,dabba)
    // p2 is int (i.e p2 is normal variable,dabba)

    //⭐️ 6 -:
    // *ptr++; ❌
    // (*ptr)++; ✅


    int x = 17;
    int* p = &x; // Here p is pointer variable
    cout << x << endl;
    cout << &x << endl;
    cout << p << endl;
    cout << *p; //⭐️ *p is a pointer that means : p ke andar jo address rakha h uss address pe jao and waha ke value print/change/access kr do.

    // ⭐️Concept NOTE: :
    // int* ptr = &x  -> ptr is a pointer means that here we declare a pointer ptr to an int x.(means ptr pointer is pointing to the address of int x). It stores the address of variable 'x'
    // cout << *ptr;  -> *ptr is called dereferencing the pointer.It gives you the value stored at the memory address that ptr points to.
    // Note: 'ptr' is the pointer. '*ptr' is not a pointer; it's the value at that address.
}