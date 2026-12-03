#include<stdio.h>

int main(){
    double x1,y1,x2,y2,x3,y3;
    printf("Enter first point x1,y1 : ");
    scanf("%lf \n %lf",&x1,&y1);
    printf("Enter second point x2,y2 : ");
    scanf("%lf \n %lf",&x2,&y2);
    printf("Enter third point x3,y3 : ");
    scanf("%lf \n %lf",&x3,&y3);

    double m1 = (y2-y1)/(x2-x1);
    double m2 = (y3-y2)/(x3-x2);

    if(m1==m2){
        printf("All 3 points fall on a straight line");
    }
    else{
        printf("3 points not fall on a st. line");
    }
    return 0;
}