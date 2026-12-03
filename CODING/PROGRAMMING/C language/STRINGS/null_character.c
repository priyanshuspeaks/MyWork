#include<stdio.h>
int main(){
    // Null character '\0' is used to identify the size of array by placing it as the last element in array or anywhere else acc to our need.
    char arr[] = {'H','e','l','l','o','\0'}; // NOTE : Now the size of string 6 and not 5 bcoz '\0' is also a character
    // so now we can print the array without knowing or counting how many elements are in the string(array)
    int i=0;
    while(arr[i] != '\0'){
        printf("%c",arr[i]);
        i++;
    }
    return 0;
}