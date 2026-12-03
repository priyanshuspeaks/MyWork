#include<stdio.h>
typedef struct student{
        int rollno;
        char name[30];
        char department[20];
        char course[20];
        int yearjoining;
    } student;

void check(student s1, student s2){
        
}
int main(){
    
    student s1,s2;
    s1.rollno = 247;
    strcpy(s1.name,"Rohit sharma");
    strcpy(s1.department,"CSE");
    strcpy(s1.course,"BTech");
    s1.yearjoining = 2022;

    strcpy(s2.name,"Virat kohli");
    strcpy(s2.department,"AI");
    strcpy(s2.course,"BTech");
    s2.yearjoining = 2024;

    check(s1,s2);
    return 0;
}