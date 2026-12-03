#include<stdio.h>
int main(){
    int r;
    printf("Enter the radius of the circle : ");
    scanf("%d",&r);
    float area = 3.14*r*r;
    float peri = 2*3.14*r;
    printf("The area of the circle is : %f\n",area);
    printf("The perimeter of the circle is : %f\n",peri);
    return 0;
}