#include<iostream>
using namespace std;
// To print an array
void display(int brr[], int size){
    // ⭐️⭐️NOTE:
    // int size = sizeof(brr)/4; // ❌ Incorrect bcoz :
    // 1. When an array is passed to a function, it decays into a pointer.
    // 2. So 'brr' is actually of type int* (i.e pointer : int* brr), not the original array. Hence sizeof Doesn’t Work Inside Function.
    // 3. sizeof(brr) gives the size of the pointer (4 or 8 bytes), not the full array. Therefore, we can't determine array length here.
    // 4. ➤ Always pass the array size separately if needed. (Always calculate size of passing array in the main funcn before passing the array and also pass the size as well).
    
    for(int i=0; i<size; i++){
        cout << brr[i] << " ";
    }
    cout << endl;
}
// To change anything in array
void change(int crr[], int size){ // ⭐️⭐️ arr ka address send hua crr ko and crr arr array ko he point krega. Therefore agar crr ko use krke kuch change laye wo arr m bhe reflect hoga. (Here crr is a pointer which points the arr array and since crr is pointer so it can access/update values to the memory location in arr)
    crr[0] = 100;
}
int main(){
    int arr[] = {1,2,3,4,5};
    int size = sizeof(arr)/4;
    // We are finding:
    // 1. Accessing the elements of array in another function.
    // 2. updation of array by passing it throungh funcn is : pass by value or pass by reference ??
    // Ans - kise bhe array ko hum funcn m send krte h to uska address send hota h to jo funcn m array bna hota (actually pe pointer hota h jo arr ka address store krega) h wo usse array ko point krta h jisko hum pass krwate h mtlb both pointing to the same memory location.
    //       so passing an array to a funcn is pass by reference.

    display(arr, size); // arr by default is &arr // Inside function: int* brr = &arr[0];
    change(arr, size);
    display(arr, size);

    // Arrays are passed as pointers, so changes reflect — but technically it is NOT pass by reference, it is pass by address (pointer).
}

// ⭐️🌟Conceptual Que -:
// Q-1: eg: brr[1] = 100; Then how the hell does this work? 🤯 “But brr is a pointer, not an array??”
// What does brr[1] REALLY mean?
// brr[1] is internally converted by the compiler to: *(brr + 1), That’s it. Now access will be done normall like pointer
// i.e *(brr + 1) -> *((address that int* brr pointer stores) + (1 * sizeof(int)) ). Thats how required memory location address get calculated.