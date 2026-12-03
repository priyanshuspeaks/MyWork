// Display this AP- 100,97,94....upto all terms which are positive
#include<stdio.h>
int main(){
    int a =100;

    // Method #1
    for(int i=1; a>0; i++){
        printf("%d ",a);
        a = a-3;
    }

    // for(int i=100 ; i>=1; i=i-3){
    //     printf("%d ",i);
    // }

    // for(int i=1 ; i<=34; i++){
    //     printf("%d ",a);
    //     a=a-3;
    // }




    return 0;
}