#include<stdio.h>
int main(){
    int n;
    printf("Enter a number : ");
    scanf("%d",&n);
    int count = 0;
    while(n!=0){
        n = n/10;
        count++;
    }
    printf("The number of digits is %d",count);








    // int q,r,x;
    
    //  for(int i=1;i<n;i++){
    //         r=n%10;
    //         q = (n-r)/10;
    //         n=q;
    //     if(q==0){
    //         printf("The number of digits is %d",i);
    //         break;
    //     }

    // }
    return 0;
}