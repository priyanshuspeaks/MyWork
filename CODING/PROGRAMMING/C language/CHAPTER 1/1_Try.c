#include<stdio.h>
#include<math.h>
int main(){
    int n;
    printf("Enter a number : ");
    scanf("%d",&n);
    
    int i=0;
    int r = 0;
    while(n>0){
        r = r*10;
        r = r + (n%10);
        n=n/10;
        i++;
    }
    printf("The reverse number is : %d",r);
    return 0;
}