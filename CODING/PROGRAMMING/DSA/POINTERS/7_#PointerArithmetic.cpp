#include<iostream>
using namespace std;
int main(){
    // Int pointer
    int x = 7;
    int* ptr = &x;
    cout << ptr << endl; // 0x16ef92ddc
    ptr++; //⭐️⭐️ in x=x+1 ek No. x m add hota h but in case of ptr = ptr+1 jis datatype ka pointer h usse size k pointer k no. of bytes ka addition hota h 
    cout << ptr << endl; // 0x16ef92de0

    /* Explanation : dc vs e0 . This address is in hexadecimal i.e 0 1 2 3 4 5 6 7 8 9 A B C D E F
    since ptr++ hua h and kyuki memory m every byte ka address hota h so ptr++ k wajhe se 4 byte address aage jayega
    i.e c->d->e->f->0 and kyuki ek round complete ho gya h to pichle number +1 aage jayega i.e d->e
    so dc->e0
    */

    // Bool pointer
    bool flag = true;
    bool* p = &flag;
    cout << p << endl; // 0x16ef92dcf
    p++;
    cout << p << endl; // 0x16ef92dd0
}