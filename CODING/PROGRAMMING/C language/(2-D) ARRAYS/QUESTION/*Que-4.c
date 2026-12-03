// write a program to print the row number having the maximum sum in a given row is max;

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
    
    int oldsum=0;
    int istore=0;
    for(int i=0; i<r; i++){ // i stand for row 
        int rowsum=0;
        for(int j=0; j<c; j++){
            rowsum += arr[i][j];
        }
        if(oldsum<rowsum){
            oldsum = rowsum;
            istore=i;
        }
    }
    
    printf("Row number having the maximum sum is %d and the max sum is is %d  ",istore,oldsum);
    return 0;
}
