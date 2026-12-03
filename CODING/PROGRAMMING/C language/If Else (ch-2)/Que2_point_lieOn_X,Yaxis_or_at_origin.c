#include<stdio.h>
int main(){
    int x,y;
    printf("Enter coordinates x,y : ");
    scanf("%d %d",&x,&y);

    if(x==0 && y==0){
        printf("Point lies on the origin");
    }
    else if(x==0){
        printf("Point lies on the Y-axis");
    }
    else if(y==0){
        printf("Point lies on the X-axis");
    }
    else{
        printf("No condition fulfilled");
    }
    return 0;
}



    