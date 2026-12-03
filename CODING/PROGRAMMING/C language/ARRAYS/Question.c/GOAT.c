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
        int count =0;
        for(int j=0; j<n; j++){
            if(arr[i] == arr[j] && i!=j){
                count++; // or count = any value other than 0
            }
        }
        if(count==0) {
            printf("Unique element is %d",arr[i]); 
            return 0;
        }
    }
    printf("\nNo duplicate element found");
    
// //   Method #2 by Boolean funcn :
    // for(int i=0; i<n; i++){
    //     bool flag = false;
    //     for(int j=0; j<n; j++){
    //         if(arr[i] == arr[j] && i!=j){
    //             flag = true;
    //         }
    //     }
    //     if(flag==false) {
    //         printf("Unique element is %d",arr[i]); 
    //         return 0;
    //     }
    // }
    // printf("\nNo duplicate element found");
    
    return 0;
}