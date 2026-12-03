#include<stdio.h>
int main(){
    char str[] = "college wallah";
    
    char* ptr = str; // yha ptr dabba h jo ke str ka address store krke rakha h &str lgane ke jarurat nhi h bcoz array pass by reference hota h. char* ptr = &str[0]; both indicates the same bcoz 1st: array k liye & ke jarurat nhi hoti due to pass by reference and 2nd: arr[0] ka address lo ya string str ka address lono dono case m first elemnet ka he address liya jata h
    // **NOTE : ptr = str; means that ptr now points to the first element or address of string or say  str[0]  

    printf("%p \n",&str[0]); // both this and bottom wala are same
    printf("%p \n",ptr);  // or &str are all same

    // printf("%s",str); // printing string without using pointer

    // Print string using Pointer :
    int i=0; // can ignore here
    while(*ptr != '\0'){
        printf("%c",*ptr);
        ptr++; // Its simple ptr dabbe m address store h agr mai usme +1 kru to uske andar ka address bhe to +1 jo jayenga na yani ke next element ka address. we know for characters address are consecutive(mtlb ek k baad ek eg: pd6cy06 than agla pd6cy07), so agar m pointer jo ke string k ek elment ko point krke la rha h usko 1 aage kr du yani next address pe la du to wo next element ko point krga na. so now i can deal with the next element. NOTE : ptr ek variable h jisme address h koi a element ka and *ptr ek pointer h jo ke uss a element ko point kr rha h aur leke aa skta h
        i++; // can ignore here
    }
    return 0;
}
   