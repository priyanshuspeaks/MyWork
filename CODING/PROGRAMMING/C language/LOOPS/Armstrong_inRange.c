#include<stdio.h>
#include<math.h>

int main(){
    
    int s;
    printf("Enter starting point of range : ");
    scanf("%d",&s);
    int e;
    printf("Enter ending point of range : ");
    scanf("%d",&e);

    printf("\nArmstrong numbers from %d to %d are : \n",s,e);

    // i ke value n mai store krunga inside the loop than n ko mai ek fresh number treat krunga jiske liye armstrong ke condition check krunga &  agar armstrong h to last m print kr dunga
    for(int i=s; i<=e; i++){
        int sum = 0;
    int original = i; // to store original value of n taki last m compare kr pau (sum vs original)
    int digits = 0; // to find how many number of digits are 

    // To count the number of digits of the number,so that power funcn m dal sku (r to the power of digits of that number)
    int n = i;
    while(n>0){
        digits++;
        n = n/10;
    }

    n = i; // bcoz due to upar wala while loop n ke value change ho gye the inside the loop so restored it
    while(n>0){
        int r = n%10;
        sum += pow(r,digits);
        sum += n*n*n;
        n = n/10;
    }
    if(sum==original) printf("%d\n",original);
    }
    return 0;
}