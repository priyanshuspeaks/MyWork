// Given a matrix having 0-1 only , find the row with the maximum number of 1's.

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
    int count=0;
    int store =0;
    int istore=0;
    for(int i=0; i<r; i++){
        count=0;
        for(int j=0; j<c; j++){
            if(arr[i][j]==1) count++;
        }
        if(store<count){
             store = count;
            istore = i;
        } 
    }
    
    printf("Row number having the maximum number of 1's is %d and number of 1 is %d  ",istore,store);
    return 0;
}
