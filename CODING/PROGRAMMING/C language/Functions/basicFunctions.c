// Sabse phyle main function chalta h
// main function chalne k bad jo external function hota h usse call hote h main function k dwara.
// kise bhe function m code line by line execute hota h.

#include<stdio.h>
void greet(){ // Here void or may be int or char or float or double or any other data type which is known as return type.
    printf("Good Morning\n");
    printf("How are you ?\n");
    return;
}
int main(){
    greet();
    greet();
    greet();
    return 0;
}
