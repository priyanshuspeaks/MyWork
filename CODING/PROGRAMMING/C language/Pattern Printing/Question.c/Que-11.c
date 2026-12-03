//    A
//   ABC
//  ABCDE
// ABCDEFG
// ...

#include<stdio.h>
int main(){
    int n;
    printf("Enter the number of rows : ");
    scanf("%d",&n);
    
    for(int i=1; i<=n; i++){
        int a=65;
        for(int j=1; j<=n+i-1; j++){
            if(j<=n-i)
                printf(" ");
            else{
                printf("%c",a);
                a++;
            }
        }
        printf("\n");
    }
    return 0;
}
