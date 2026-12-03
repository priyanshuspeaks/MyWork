// Sort an array of 0s, 1s and 2s
// Given an array of sizeN containing only Os, 15, and 2s; sort the array in ascending order.

// https://www.geeksforgeeks.org/problems/sort-an-array-of-0s-1s-and-2s4231/1?page=1&difficulty%255B%255D=0&categoryl%255D=Arrays&sortBy=submissions

#include<iostream>
using namespace std;
int main(){
    int n;
    cout << "Enter size of array : ";
    cin >> n;
    
    int arr[n];
    int count0 =0, count1 = 0, count2 = 0;;

    cout << "Enter 0s, 1s or 2s element : ";
    for(int i=0; i<n; i++){
        cin >> arr[i];
        if(arr[i]==0) count0++;
        else if (arr[i]==1) count1++;
        else if(arr[i]==2) count2++;
        else{
            cout << "Invalid Input";
            return 0;
        }
    }
    for(int i=0; i<n; i++){
        if(i<count0) arr[i]=0;
        else if(i< count0+count1 && i>=count0 ) arr[i]=1;
        else arr[i] =2;  // (i<count0+count1+count2 && i>=count0+count1) 
    }
    for(int i=0; i<n; i++){
        cout << arr[i] << " ";
    }
}




// 👉PRO WAY to solve (I didnt read it - saved it for later view)

#include<iostream>
using namespace std;

int main(){
    int n;
    cout << "Enter size of array : ";
    cin >> n;

    int arr[n];
    cout << "Enter only 0s, 1s or 2s : ";
    for(int i = 0; i < n; i++){
        cin >> arr[i];
    }

    int low = 0, mid = 0, high = n - 1;

    // Sort the array using Dutch National Flag algorithm
    while(mid <= high){
        if(arr[mid] == 0){
            // Swap arr[low] and arr[mid], move both forward
            swap(arr[low], arr[mid]);
            low++;
            mid++;
        }
        else if(arr[mid] == 1){
            // If 1, just move mid forward
            mid++;
        }
        else if(arr[mid] == 2){
            // Swap arr[mid] and arr[high], move high backward
            swap(arr[mid], arr[high]);
            high--;
        }
        else {
            // Invalid input
            cout << "Invalid Input";
            return 0;
        }
    }

    cout << "Sorted Array: ";
    for(int i = 0; i < n; i++){
        cout << arr[i] << " ";
    }
}