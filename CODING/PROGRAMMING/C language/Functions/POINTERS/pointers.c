// ⭐️jab bhe address print krna hona we use %p
#include <stdio.h>

int main(){
    int a = 5;

    int* x = &a; // int* -> integer k addres store krta h. Yha x name ka ek dabba bna jo ke a ke adress ko store krega. here int *x indicates address ko store krne wala dabba.

    int** y = &x; // int** -> int* ka address store krta h.

    printf("%d \n", a); // 5   // C lang m %p se address print hota h.

    printf("%p \n", &a); // This will print address of a dabba. using %p we print address of a (or address of memory where dabba a is created & kept by computer)
    printf("%p \n", x);  // this and upper wala both print the same thing that is address of a.

    printf("%p \n", &x); // This will print address of x wala dabba

    printf("%d \n", *x); // *x is POINTER (single pointer). This will print : x dabbe k andar jis bhe variable (dabbe) ka address store h uske value ko print kro
                         // In short : x ke andar jo address h uss pe jao aur uss address pe ka value ko leke aaoo
    printf("%p \n", *y); // %p and not %d bcoz *y k andar address h na ke integer.
                          // y m jo address h uss address pe jo chiz pra hua h usko leke aa (uspe a ka address pra hua h )

    printf("%d \n", **y); // **y is Double POINTER. This means that int** y ke andar jo int* x ke address h uske dabbe pe jake usme jo variable ka address store h uske value ko leke print kro

    printf("%p \n", &*x); // boss both of these two - this and bottom wala are same that is going to print address of a
    printf("%p \n", &a);

    // since a = 5 if we do :
    *x = 7;
    printf("%d", a); // = 7 that means :
    // that means Pointers ke help se kese dusre ke address ke help se he uske value ko change kr pa rhe h. So if we know address of any variable than we can change its value using address.

    return 0;
}

// pointer ka address , variable ka address
// For eg: int *x ke andar variable a ka address h and int **y ke andar pointer *x ka address h