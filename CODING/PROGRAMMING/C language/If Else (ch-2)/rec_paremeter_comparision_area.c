#include<stdio.h>
int main(){
    int l,b,ar,per;
    printf("Enter length of rec : ");
    scanf("%d",&l);
    printf("Enter breadth of rec : ");
    scanf("%d",&b);

    ar = l*b;
    per = 2*(l+b);

    if(ar>per){
        printf("Area is greater than Perimeter");
    }
    else if(ar==per){
        printf("Both are Equal");
    }
    else {
        printf("Area is greater than Perimeter");
    }

    return 0;
}