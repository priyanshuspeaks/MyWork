#include<stdio.h>
int main(){
    int x=2;
    printf("%d\n",x);
    x++;
    printf("%d\n",x);
    ++x;
    printf("%d\n",x);

    printf("%d\n",x++); // x++ means,use x then increment

    printf("%d\n",++x); // ++x means,increment it than use


    int y=8;
    printf("\n%d\n",y);
    y--;
    printf("%d\n",y);
    --y;
    printf("%d\n",y);

    printf("%d\n",y--);

    printf("%d",--y);

    return 0;
}