// r👉 0 1 3 4 5 6
// i👇 
// 1   1
// 2   1 1
// 3   1 2 1
// 4   1 3 3 1
// 5   1 4 6 4 1
// 6   1 5 10 10 5 1

    // Note : pascal triangle ka each element is equal to the sum of the two elements above it.
    // ⭐️⭐️NOTE : Code logic - pascal triangle ka each element is iCr where i is the row number and r is the column number in which the element is present.
    
#include<stdio.h>

// NOTE : first number of each row is always 1.

int main(){
    int n,r;
    printf("Enter n : ");
    scanf("%d",&n);

    

    for(int i=0; i<=n; i++){ // n hamara yha i h jo ke rows k liye h
        int x=1;
        for(int j=1; j<=n-i; j++){ // for spaces
            printf(" ");
        }
        for(int j=0; j<=i;  j++){ //// j hmara yha r h jo ke each row line m number k liye h(column)
            printf("%d ",x);
             x=x*(i-j)/(j+1);
        }
        printf("\n");
    }
    return 0;
}