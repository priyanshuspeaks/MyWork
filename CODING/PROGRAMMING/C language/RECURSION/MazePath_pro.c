// Ess method me hum assume krenge ke person (n rows, m column) se start kr rha h aur usko right or down jaye hue (1,1) pe phauchna h. clearly es case m (n,m) se start krne pe n & m continious dec hoga na ke inc and at last (1,1) pe aa jayega.

#include<stdio.h>

int mazepro(int n, int m){
    int rightways = 0;
    int downways = 0;
    if(n==1 && m==1) return 1;
    if(n==1){
        rightways += mazepro(n,m-1);
    }
    if(m==1){
        downways += mazepro(n-1,m);
    }
    if(n>1 && m>1){
        rightways += mazepro(n,m-1);
        downways += mazepro(n-1,m);
    }
    int totalways = rightways + downways;
    return totalways;
}

int main(){
    int n;
    printf("Enter number of Rows : ");
    scanf("%d",&n);
    int m;
    printf("Enter number of columns : ");
    scanf("%d",&m);
    int Ans = mazepro(n,m);
    printf("%d",Ans);
    return 0;
} 