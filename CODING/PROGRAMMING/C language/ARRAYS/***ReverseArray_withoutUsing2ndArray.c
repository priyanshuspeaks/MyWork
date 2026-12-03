// QUE - Write a program to copy the content of one array into the another in the reverse order
#include<stdio.h>

void reverse(int arr[],int n){
    for(int i=0,j=n-1; i<=j; i++,j--){
        // arr[i] and arr[j] are going to be swaped: //When reversing an array, you need to swap the first element with the last, the second with the second last, and so on, until the middle of the array. 
        int temp = arr[i];
        arr[i] = arr[j]; // for eg: if n=6 than index 0 pe index 5 ke value dal gye ess code line k karan
        arr[j] = temp;  // for eg: so than yha index 5 pe index 0 ke value dal gye (therefore value get exchanged)
    }
    return;
}
int main(){
    int n;
    printf("Enter the size of Array : ");
    scanf("%d",&n);
    
    int arr[n];
    for(int i=0; i<n; i++){ // array ke values liya
        printf("Enter element number %d : ",i+1);
        scanf("%d",&arr[i]);
    }
    reverse(arr,n); // reverse function se values ko reverse kra
    for(int i=0; i<n; i++){ // than array with reverse value ko print krne k liye loop use kiya
        printf("%d ",arr[i]);
    }
        return 0;
    }