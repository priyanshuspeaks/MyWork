#include<stdio.h>
int main(){
    typedef struct book{
        char name[50];
        int noOfPages;
        float price;
    } b; // now both become same (declaration) : struct book book1; <-> b book1;
    
    b book1; // struct book book1; - mtlb book datatype ka ek book1 name ka dabba bna 
    b book2; // struct book book2;

    return 0;
}