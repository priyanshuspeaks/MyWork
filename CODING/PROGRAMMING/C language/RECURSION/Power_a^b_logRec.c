#include<stdio.h>

int powerlog(int a, int b){
    if(b==0) return 1; // base condn
    int x = powerlog(a,b/2); 
    if(b%2==0) // for dealing with even power(b) to a
        return x * x;  // eg: 2^4=2^2*2^2 -> 2^2=2^1*2^1 -> 2^1= 2^0*2^0 and we know 2^0=1 that is what we included it into base condition
    else // for dealing with odd power(b) to a
        return x * x * a;  // eg: 2^3=2^1*2^1*2 -> 2^1=2^0*2^0*2 
}
int main(){
    int a,b;
    printf("Enter base : ");
    scanf("%d",&a);
    printf("Enter exponent : ");
    scanf("%d",&b);
    int Ans = powerlog(a,b);
    printf("%d",Ans);
    return 0;
}