#include<stdio.h>
int main(){
    int n;
    printf("Enter the size of Array : ");
    scanf("%d",&n);
    
    int arr[n];
    for (int i = 0; i < n; i++) {
        printf("Enter element number %d : ", i + 1);
        scanf("%d", &arr[i]);
    }

    for(int i=0; i<n; i++){
        for(int j=i+1; j<n; j++){
            if(arr[i] == arr[j]){
                printf("Duplicate element is : %d",arr[i]);
                return 0;
            }
        }
    }
    printf("No duplicate element found");
    return 0;
}