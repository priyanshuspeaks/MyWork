#include<stdio.h>
#include<string.h>

int main(){
    struct person{
        char name[30];
        float salary;
        int age;
    } p1,p2;

    strcpy(p1.name,"Sarthak");
    p2.age = 26;

    printf("%s\n",p1.name);
    printf("%d\n",p2.age);
    return 0;
}