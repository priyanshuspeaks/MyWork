#include<stdio.h>
#include<string.h>
int main(){

// #1 - To know size of the string : 
    char str[] = "This is Priyanshu";
    int size = sizeof(str);  // gives u size including '\0'
    // int size = strlen(str); // gives u size excluding '\0'

    printf("%d",size);



// #2 - Copy content of str1 to str2 (Deep Copy)
    char str1[] = "Hello bro!";
    char str2[11];
    strcpy(str2,str1);
    printf("\n%s",str2);

    // modification for deep copy or not?
    str1[0] = 'B';
    printf("\n%s",str1);
    printf("\n%s",str2);



// #3 - Given two strings s1 and s2, merge content of s1 string with s2 and store the result in s1 
    char s1[15] = "Priyanshu"; // size >= 15 (minumum size to store content of s1 and s2 in s1 is 15)
    char s2[] = "Kumar";
    strcat(s1,s2);
    printf("\n%s",s1);
    return 0;
}