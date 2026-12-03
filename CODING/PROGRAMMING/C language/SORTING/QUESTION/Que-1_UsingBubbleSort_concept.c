// Que- Given an array of integers, move all the zeros present in the array to the end while maintaining the relative order of the non-zero elements. (The order of all other elements should be same.)

#include<stdio.h>
int main(){
    int n;
    printf("Enter the size of the array: ");
    scanf("%d",&n);

    int arr[n];
    // int arr[] = {5,0,2,0,0,4,1,3,0,7};
    printf("Enter the elements of the array: ");
    for(int i=0;i<n;i++){
        scanf("%d",&arr[i]);
    }
    for (int i = 0; i < n - 1; i++) {  // Number of passes (Bubble Sort-like)
        for (int j = 0; j < n - 1 - i; j++) {  // Compare adjacent elements
            if (arr[j] == 0 && arr[j + 1] != 0) {  // Swap zero with next non-zero (Firstly i think ke yaar left m kha tak rokna h pta he nhi chlega, than 2nd approach ke index-0 tk he jayenge bass apne condition check ko aysa dalo ke wha tk pauch bhe gaye aur problem bhe na aaye)
            //Note: Yes, the code will still run correctly, even if you remove arr[j + 1] != 0.However,it will become less efficient because unnecessary swaps will occur. (zero swaps with anything on its right, even if it’s another zero, leading to inefficiency).
                int temp = arr[j];
                arr[j] = arr[j + 1];
                arr[j + 1] = temp;
            }
        }
    }
    printf("The array after moving all zeros to the end is : ");
    for(int i=0; i<n; i++){
        printf("%d ",arr[i]);
    }
    return 0;
}

//Algorith #2 ;

//  // Two-pointer approach: Move non-zero elements to the front
//     int index = 0; // Tracks position to place non-zero elements

//     for (int i = 0; i < n; i++) {
//         if (arr[i] != 0) {
//             // Swap only if i and index are different (avoids unnecessary swaps)
//             if (i != index) {
//                 int temp = arr[i];
//                 arr[i] = arr[index];
//                 arr[index] = temp;
//             }
//             index++;
//         }
//     }