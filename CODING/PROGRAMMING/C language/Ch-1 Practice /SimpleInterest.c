// To calculate simple interest. Formula is SI = (P*R*T)/100 where P-principal interest, R-rate of interest, T-time period
#include<stdio.h>
int main(){
    float p,r,t,SI; // 4 seperate dabbe create ho gye jisme ke m value dalunga niche dekho
    p = 80;
    r = 8;
    t = 2;
    SI = (p*r*t)/100;
    printf("%f",SI);
    return 0;
}
/* Method 2 will be:
    float p = 80;
    float r = 8;
    float t = 2;
    float SI = (p*r*t)/100;
    printf("%f",SI);
    return 0;
    */