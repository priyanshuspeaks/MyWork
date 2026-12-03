#include<stdio.h>
#include<stdbool.h>

int main(){
    typedef struct date{
        int date;
        int month;
        int year;
    } date;

    date a,b;

    a.date = 17;
    a.month = 3;
    a.year = 2005;

    b.date = 18;
    a.month = 12;
    a.year = 2007;

    // if(a==b) printf("Dates are equal"); ❌ wrong!!!
    // else printf("Dates are unequal");  ❌

    // To compare make any valid logic :
    bool flag = true;
    if(a.date != b.date) flag = false;
    if(a.month != b.month) flag = false;
    if(a.year != b.year) flag = false;

    if(flag == true) printf("Dates are same");
    else printf("Dates are different");

    return 0;
}