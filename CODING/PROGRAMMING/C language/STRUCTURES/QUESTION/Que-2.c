#include<stdio.h>
int main(){
    typedef struct cricketer{
        char name[25];
        int age;
        int TestMatchNo;
        float avgruns;
    } records;

    records arr[4];
    for(int i=0; i<4; i++){
        printf("Enter name of player %d : ",i+1);
        scanf(" %[^\n]",arr[i].name); //Imp** The space in " %[^\n]" tells scanf to skip all whitespace (including \n, spaces, tabs).
        getchar();  // Imp** Needed to remove '\n' before string input, so that '\n' does not be read by string input when loops run again bcoz: '\n' remians in the buffer so it need to be consumed.

        printf("Enter age of player %d : ",i+1);
        scanf("%d",&arr[i].age);

        printf("Enter No of Test matches played of player %d : ",i+1);
        scanf("%d",&arr[i].TestMatchNo);

        printf("Enter Avg runs player %d : ",i+1);
        scanf("%f",&arr[i].avgruns);
    }

    for(int i=0; i<4; i++){
        printf("Name : %s\nAge : %d\nNo. of Test Matches played : %d\nAvg. Run : %f\n",arr[i].name,arr[i].age,arr[i].TestMatchNo,arr[i].avgruns);
    }
    return 0;
}