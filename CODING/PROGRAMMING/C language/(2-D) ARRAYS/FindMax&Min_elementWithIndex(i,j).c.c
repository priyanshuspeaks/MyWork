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
    int storeMax = INT_MIN ;
    int storeMin = INT_MAX;
    int imin=0, jmin=0;
    int imax=0, jmax=0;
    for(int i=0; i<r; i++){
        for(int j=0; j<c; j++){
            if(storeMax<arr[i][j]){
                storeMax=arr[i][j];
                imax=i;
                jmax=j;
            }
            if(storeMin > arr[i][j]){
                storeMin = arr[i][j];
                imin=i;
                jmin=j;
            }
        }
    }
    
    printf("Max element in the matrix is %d and its index is (%d,%d)\n",storeMax,imax,jmax);
    printf("Min element in the matrix is %d and its index is (%d,%d)\n",storeMin,imin,jmin);
    return 0;
}
