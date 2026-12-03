#include<stdio.h>

int main(){
    // Method #1 :
    int arr[4];
    printf("Enter first element : ");
    scanf("%d",&arr[0]);
    printf("Enter second element : ");
    scanf("%d",&arr[0]);
    printf("Enter second element : ");
    scanf("%d",&arr[0]);
    printf("Enter second element : ");
    scanf("%d",&arr[0]);


    // Method #2 :
    int ar[5];
    for(int i=0; i<=4; i++){
        printf("Enter element number %d : ",i+1);
        scanf("%d",&ar[i]);
    }
    // To print that array we can do this:
    printf("ar[5] = ");
    for(int i=0; i<=4; i++)
        printf("%d,",ar[i]);

    return 0;
}