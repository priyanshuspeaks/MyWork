#include<stdio.h>
int main(){
    int n;
    printf("Enter the number of elements in the array: ");
    scanf("%d",&n);
    int arr[n];
    printf("Enter the elements in the array: ");
    for(int i=0; i<n; i++){
        scanf("%d",&arr[i]);
    }
    // Insertion Sort - swaping from end till the element find its position. Means that ek element ko pakro jo ke index-1 wala hona chaiye usko uske pichle element se compare kro agar bara mile to swap kr dena.( Insertion Sort starts from index 1 instead of 0 because: 1.	The first element (arr[0]) is already considered sorted (a single element is always sorted). 2.	We begin inserting elements one by one from the second element (arr[1]) onwards. 	3.	Each new element is compared with the previous elements (left side) and placed in the correct position, If we start from 0, there’s no previous element to compare with..) 
    // ⭐️⭐️IN short : every element starting from index-1 is trying to go to its lowest position or say correct position acc to the ascending order. so wo aapne sahi position dhundne k liye aapne se pichle elemnt se comparison krega and swap hoga agar bada mila (smaller left ke aur jata jayega).
    // Another way to think the same logic is : mai ushorted array k 1st element ko pakrenge aur usko sorted array k every element se compare krenge jab tk wo selcted element uske sahi position pe nhi pahuch jata. (usorted element k element se compare nhi krna h uss 1st element ).

    for(int i=1; i<n; i++){ 
        for(int j=i; j>0;j--){
            if(arr[j]<arr[j-1]){ // agar selected element apne pichle element se chota h to jhage badalna hoga so swap hoga and process goes on till index-0 checking
                int temp = arr[j];
                arr[j] = arr[j-1];
                arr[j-1] = temp;
            }
        }
    }
    printf("The sorted array is :\n");
    for(int i=0; i<n; i++){
        printf("%d ",arr[i]);
    }
    return 0;
}

// Time complexity : 
// worst case : O(n^2) - when the array is in descending order and we have to swap every element with its previous element.
// avg. case : O(n^2) - when the array is in random order and we have to swap every element with its previous element.
// best case : O(n) - when the array is already sorted and we don't have to swap any element with its previous element.
// NOTE: But number of passes will be n-1 in every case for n elements in any order of array.
// Space complexity : O(1) - no extra space is used.

// Insertion sort is a stable sort algorithm. It means that the relative order of equal elements is preserved in the sorted output.
// while bubble sort is not a stable sort algorithm. It means that the relative order of equal elements is not preserved in the sorted output.
// And selection sort is also not a stable sort algorithm. It means that the relative order of equal elements is not preserved in the sorted output.