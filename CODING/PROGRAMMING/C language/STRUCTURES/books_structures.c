#include<stdio.h>
#include<string.h>

int main(){
    struct book{
        char name[50];
        int noOfPages;
        float price;
    } a,b,c;

    a.noOfPages = 100;
    a.price = 499.9;
    strcpy(a.name,"Secret Seven"); // since we cant do this a.name = "Secret seven" so a.name m bharne k liye -  "secret seven" name ke ek new string bnaya than uske content ko a.name string m copy kr

    b.noOfPages = 220;
    b.price = 280;
    strcpy(b.name,"The Power of subconsious mind");

    printf("Name of book : %s\n",a.name);
    printf("Price : %f\n",a.price);
    printf("No of pages : %d\n",a.noOfPages);

    printf("Name of book : %s\n",b.name);
    printf("Price : %f\n",b.price);
    printf("No of pages : %d\n",b.noOfPages);

    return 0;
}