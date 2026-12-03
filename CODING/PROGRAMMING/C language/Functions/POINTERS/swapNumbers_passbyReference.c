#include<stdio.h>

void swap(int* x, int* y){ // a and b ke address ko store krne kliye int* dabba bnaya gya and address store kra gya
    int temp; // ek integer store krne k variable (dabba)
    temp = *x; // *x is the value of variable wo variable(a) jiska address x mai store h. so a ke value temp m dala gya
    *x = *y; // *y is value of b jisko *x yani a mai dala gya
    *y = temp; // finally temp ke value jisme ke a ke value h usko *y yani ke b mai dala gya

// **NOTE : a & b ke value ko uske address pe jake change kiya gya h so iska mtlb aab ye a & b ke value each & every function m change ho jayega.
    return;
 }

int main(){
    int a = 2;
    int b = 9;

    swap(&a,&b); // passing the address of a and b to swap() is known as Pass by Reference.
    
    printf("a is : %d",a);
    printf("b is : %d", b);
    return 0;
}