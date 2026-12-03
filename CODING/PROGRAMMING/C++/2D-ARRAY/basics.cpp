// arr[r][c]; where r is the row element which start from 0 to r-1 and c is the column element which also start from 0 goes to c-1
// eg : brr[1][4]= 100; means that element jo ke row No.1 and column No.4 pe h usme 100 daal do.
#include<iostream>
using namespace std;
int main(){
    int a[2][3]; // on decoding this : for r=0 -> c = 0, 1 & 2 and for r=2 -> c = 0, 1 & 2 
// bcoz:
// r👉    0       1      2
// c👇 
//  0   a[0][0] a[0][1] a[0][2]
//  1   a[1][0] a[1][1] a[1][2]

    
    
//  To print any array :

    int arr[2][2] = {{1,2},{3,4}}; // ** Thinking approach : r no. of pairs hai each pair mai c elements honge
    // OR arr[2][2] = {1,2,3,4}
    int r =2, c=2;

    // **NOTE : eg: arr[ ][3] = {2,4,6,1,2,3} -> Here automatically r=3 ho jayega, computer samaj lega and voce versa if r=2 rehta and c blank hota to automatically c=3 ho jata.

    for(int i=0; i<r; i++){
        for(int j=0; j<c; j++){
            printf("%d ",arr[i][j]);
        }
        printf("\n");
    }


    // Method #1 to take input: 
    a[0][0] = 1;
    a[0][1] = 12;
    a[0][3] = 5;
    a[1][0] = 33; 
    //..........

    //Method #2 : taking input using loop:
    int ar[3][3];
    int r=3, c=3;
    for(int i=0; i<r; i++){
        for(int j=0; j<c; j++){
            printf("arr[%d][%d] = ", i, j);
            scanf("%d",&ar[i][j]); // for this case of r=c=3 arr[i][j] mai 9 times scanf ke value le jayegi
        }
    }
    printf("\n");

}