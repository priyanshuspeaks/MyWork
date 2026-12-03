// Source, Helper, Destination
// mera kaam h small pyramid ko source se helper pe rakhna and uss k base of that pyramid ko Destination pe rakhna.
// And yhi process recurrisively hota jayega For Eg : 
// now m last wale base ko bhul jaunga jo maine phyle destination pe rakha tha  and treating that big pyramid as a new problem.
// now uss big pyramid ka base h aur small pyramid ko helper pe le jana h and uss small pyramid ka base ko destination pe rakhna hoga.

#include<stdio.h>

void tower(int n, char s, char h, char d){
    if(n==0) return;
    tower(n-1,s,d,h);
    printf("%c -> %c\n",s,d);
    tower(n-1,h,s,d);
    return;
}

int main(){
     int n;
     printf("Enter number of disks : ");
     scanf("%d",&n);

     tower(n,'1','2','3');
    return 0;
}