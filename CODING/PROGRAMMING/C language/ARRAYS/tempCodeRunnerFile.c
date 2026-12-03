#include<stdio.h>
int main(){
    int n;
    printf("Enter size of Array : ");
    scanf("%d",&n);
    int arr[n];

    int sum=0;
    for(int i=0; i<n; i++){
        printf("Enter element number %d : ",i+1);
        scanf("%d",&arr[i]);
        sum =sum + arr[i];
    }
    printf("Sum is : %d",sum);
    return 0;
}