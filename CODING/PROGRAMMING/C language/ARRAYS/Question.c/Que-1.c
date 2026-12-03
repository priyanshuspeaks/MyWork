// jin students ke marks less than 35 h unka roll number (yha index maan lo) ko print kro
#include<stdio.h>
int main(){
    int marks[10];
    for(int i=0; i<=9; i++){
        printf("Enter marks of student number %d : ",i+1);
        scanf("%d",&marks[i]);
    }
    for(int i=0; i<=9; i++){
        if(marks[i]<35) printf("%d\n",i);
    }
    return 0;
}