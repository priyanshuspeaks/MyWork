// when you actually pass the array as an argument to a function than actually the address of the first element of the array has been passed (i.e pass by reference).  
#include<stdio.h>

void function(int x[]){
    int temp = x[0];
    x[0] = x[1];
    x[1] = temp;
    return;
}

int main(){
    int arr[2]= {7,9};
    printf("%d %d\n",arr[0],arr[1]);
    function(arr); // yha pass by reference hoga - i.e : array ke address pass hogi
    printf("%d %d\n",arr[0],arr[1]);
    return 0;
}