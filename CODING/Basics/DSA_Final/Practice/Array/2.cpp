// union and intersection of two sorted array.
#include<iostream>
using namespace std;
int max(int a, int b){
    if(a>b) return a;
    else return b;
}
int min(int a, int b){
    if(a<b) return a;
    else return b;
}
int main(){
    int arr[] = {2,4,6,8,10,12};
    int brr[] = {1,2,3,4,7,9,10,11};

    int size_a = sizeof(arr)/sizeof(arr[0]);
    int size_b = sizeof(brr)/sizeof(brr[0]);

    //Intersection
    int inter[min(size_a,size_b)];
    int* ptr_a = arr;
    int* ptr_b = brr;

    int index =0;
    while(*ptr_a < arr[size_a - 1]){
        if(*ptr_a == *ptr_b) inter[index++;] = *ptr_a;
        ptr_b++;
        if(*ptr_b == size_b) ptr_a++;
    }
    for(int i=0; i<)



    // int match =0;
    // for(int i=0; i<size_a; i++){
    //     for(int j=0; j<size_b; j++){
    //         if(arr[i]==arr[j]) match++;
    //     }
    // }

    // int un[match];
    // int index =0;
    // for(int i=0; i<size_a; i++){
    //     for(int j=0; j<size_b; j++){
    //         if(arr[i]==arr[j]) un[index++] =arr[i];
    //     }
    // }

    // for(int i=0; i<match; i++){
    //     cout << un[i] << " ";
    // }

}