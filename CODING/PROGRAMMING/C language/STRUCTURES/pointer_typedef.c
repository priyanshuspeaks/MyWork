#include<stdio.h>

typedef int* intpointer;

int main(){
    int a = 5, b = 7; //✅
    // int* x = &a, y = &b; //❌ - this is wrong either u have to declare both saperately or use typedef to change name than i will definitely work!
    //int* x = &a;
    //int* x = &b;
    //OR
    intpointer x = &a, y = &b;
    printf("%p\n",x);
    printf("%p\n",y);
    
    return 0;
}