// To calculate percentage of 4 subjects whose marks are out of 40
#include<stdio.h>
int main(){
    float m1 = 28; //marks of 1st subject
    float m2 = 36; //marks of 2nd subject
    float m3 = 34; //marks of 3rd subject
    float m4 = 39; //marks of 4th subject
    float P = ((m1 + m2 + m3 + m4) *100)/ 160;
    printf("The Percentage is %f",P);
    return 0;
}