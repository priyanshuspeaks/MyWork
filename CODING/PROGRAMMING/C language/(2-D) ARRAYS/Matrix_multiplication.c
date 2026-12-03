// condition for matrix multiplication c1 == r2;
// new matrix have dimension r1 x c2
#include<stdio.h>

int main(){
    int r1,c1;
    printf("Enter number of rows in first matrix : ");
    scanf("%d",&r1);
    printf("Enter number of columns in first matrix : ");
    scanf("%d",&c1);
    int r2,c2;
    printf("Enter number of rows in second matrix : ");
    scanf("%d",&r2);
    printf("Enter number of columns in second matrix : ");
    scanf("%d",&c2);

    // checking matrix multiplication condition
    if(c1!=r2){
        printf("Matrix rows/column input is INVALID");
        return 0;
    }

    int matrix1[r1][c1], matrix2[r2][c2];

    // Input elements of the first matrix
    printf("Enter elements of the first matrix:\n");
    for (int i = 0; i < r1; i++) {
        printf("Enter %d elements in row number %d : \n",c1,i+1);
        for (int j = 0; j < c1; j++) {
            scanf("%d", &matrix1[i][j]);
        }
    }

    // Input elements of the second matrix
    printf("Enter elements of the second matrix:\n");
    for (int i = 0; i < r2; i++) {
        printf("Enter %d elements in row number %d : \n",c2,i+1);
        for (int j = 0; j < c2; j++) {
            scanf("%d", &matrix2[i][j]);
        }
    }
    // Matrix multiplication logic
    int result[r1][c2];
    for(int i=0; i<r1; i++){ 
        for(int j=0; j<c2; j++){
            result[i][j] = 0;
            for(int k=0; k<c1; k++){  // or k<c1 , since c1==r2
                result[i][j] += matrix1[i][k] * matrix2[k][j];
            }
        }
    }
    
    // printing the resultant matrix
    printf("Multiplication of matrix 1 and matrix 2 is:\n");
    for(int i = 0; i < r1; i++) {
    for(int j = 0; j < c2; j++) {
        printf("%d ", result[i][j]); // Use %4d for uniform spacing
    }
    printf("\n");
    }

    return 0;
}