// string is nothing but array which stores characters - character array
#include<stdio.h>
int main(){
    char arr[4] = {'a','b','c','z'};
    //printing address of characters in array
    // charc stores 1 byte in the memorey for each character - so their address in array are continious by 1
    printf("%p\n",&arr[0]);
    printf("%p\n",&arr[1]);
    printf("%p\n",&arr[2]);
    printf("%p\n",&arr[3]);

// Printing Ascii value of some characters:
    char ch = 'A';
    printf("%d\n",ch);
    ch = 'a';
    printf("%d\n",ch);
    ch = '1';
    printf("%d\n",ch);

    //Type casting : 
    // char ch = 'B';
    // int x = (int)ch;
    // printf("%c",ch);

    // print "Hello World" using strings
    char Arr[11] = {'H','e','l','l','o',' ','W','o','r','l','d'};
    for(int i=0; i<11; i++){
        printf("%c",Arr[i]);
    }
    int x=0;
    printf("%c",x);


    return 0;
}