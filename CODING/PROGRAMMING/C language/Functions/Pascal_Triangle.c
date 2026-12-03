// r👉 0 1 3 4 5 6
// i👇 
// 1   1
// 2   1 1
// 3   1 2 1
// 4   1 3 3 1
// 5   1 4 6 4 1
// 6   1 5 10 10 5 1


#include<stdio.h>

int fact(int n){
    int product =1;
    for(int i=1; i<=n; i++){
        product = product * i;
    }
    return product;
}

int ncr(int n, int r){
   return fact(n)/(fact(r)*fact(n-r));
}

int main(){
    int n;
    printf("Enter n : ");
    scanf("%d",&n);

    for(int i=0; i<=n; i++){ // n hamara yha i h jo ke rows k liye h
        for(int j=1; j<=n-i; j++){ // for spaces
            printf(" ");
        }
        for(int j=0; j<=i;  j++){ //// j hmara yha r h jo ke each row line m number k liye h(column)
            printf("%d ",ncr(i,j));
        }
        printf("\n");
    }
    return 0;
}