#include<stdio.h>
int main(){
    int n;
    printf("Enter size of Array : ");
    scanf("%d",&n);
    int arr[n];

    int product=1;
    for(int i=0; i<n; i++){
        printf("Enter element number %d : ",i+1);
        scanf("%d",&arr[i]);
        product = product * arr[i];
    }
    printf("Product is : %d",product);
    return 0;
}