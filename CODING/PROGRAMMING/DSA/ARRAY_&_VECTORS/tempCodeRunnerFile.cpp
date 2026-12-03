
#include<iostream>
using namespace std;
//To print an array
void display(int brr[], int size){
    int size = sizeof(brr)/4;
    // ⭐️⭐️NOTE : 
    for(int i=0; i<size; i++){
        cout << brr[i] << " ";
    }
    cout << endl;
}
// To change anything in array
void change(int crr[], int size){ // ⭐️⭐️ arr ka address send hua crr ko and crr arr array ko he point krega. Therefore agar crr ko use krke kuch change laye wo arr m bhe reflect hoga.
    crr[0] = 100;
}
int main(){
    int arr[] = {1,2,3,4,5};
    int size = sizeof(arr)/4;
    // We are finding:
    // 1. Accessing the elements of array in another function.
    // 2. updation of array by passing it throungh funcn is : pass by value or pass by reference ??
    // Ans - kise bhe array ko hum funcn m send krte h to uska address send hota h to jo funcn m array bna hota h wo bhe usse array ko point krta h jisko hum pass krwate h mtlb keh skte ho ke both are same array.
    //       so passing an array to a funcn is pass by reference.
    display(arr, size); // arr by default is &arr
    change(arr, size);
    display(arr, size);
}