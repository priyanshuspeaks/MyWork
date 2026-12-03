// Given a matrix a of dimension n x m And two coordinates (l1,r1) and (l2,r2). Return the sum of the Rectangle from (l1,r1) to (l2, r2)

#include<stdio.h>
#include<limits.h>
int main(){
    int r,c;
    printf("Enter no. of rows of the matrix : ");
    scanf("%d",&r);
    printf("Enter no. of columns of the matrix : ");
    scanf("%d",&c);
    int arr[r][c];
    for(int i=0; i<r; i++){
        printf("Enter %d elements in row number %d : \n",c,i+1);
        for(int j=0; j<c; j++){
            scanf("%d",&arr[i][j]);
        }
    }
    int l1,r1,l2,r2;
    int sum=0;
    printf("Enter starting coordinate of rectangle part : \n");
    scanf("%d%d",&l1,&r1);
    printf("Enter ending coordinate of rectangle part : \n");
    scanf("%d%d",&l2,&r2);
    for(int i=l1; i<=l2; i++){
        for(int j=r1; j<=r2; j++){
            sum += arr[i][j];
        }
    }
    
    printf("Sum of required elements from starting to ending of rectangle part is %d  ",sum);
    return 0;
}
