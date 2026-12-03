#include<stdio.h>
int main(){
    int m1,m2,m3,m4,m5;
    printf("Enter marks of 5 subjects : ");
    scanf("%d %d %d %d %d",&m1,&m2,&m3,&m4,&m5);
    int sum = m1+m2+m3+m4+m5;
    float per;
    per = (sum*100)/500;
    printf("The sum of 5 subjects is : %d\n",sum);
    printf("The percentage is : %f\n",per);
    return 0;
}