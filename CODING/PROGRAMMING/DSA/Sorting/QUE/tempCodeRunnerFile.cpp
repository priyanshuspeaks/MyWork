// Link
// https://www.geeksforgeeks.org/problems/equilibrium-point-1587115620/1?page=1&difficultyll=0&category%255B%257C=Arrays&sortBy=submissions


// // 👉M#1 - Without using sorting
// #include<iostream>
// using namespace std;

// int main() {
//     int n1, n2;
//     cout << "Enter size of 1st array: ";
//     cin >> n1;
//     cout << "Enter size of 2nd array: ";
//     cin >> n2;

//     int arr1[n1], arr2[n2];
//     cout << "Enter elements of 1st array: ";
//     for(int i = 0; i < n1; i++) {
//         cin >> arr1[i];
//     }

//     cout << "Enter elements of 2nd array: ";
//     for(int i = 0; i < n2; i++) {
//         cin >> arr2[i];
//     }

//     int unique[200]; // max possible combined size
//     int index = 0;

//     // Add elements from arr1 to unique[] only if not already added
//     for(int i = 0; i < n1; i++) {
//         bool alreadyPresent = false;
//         for(int j = 0; j < index; j++) {
//             if(unique[j] == arr1[i]) {
//                 alreadyPresent = true;
//                 break;
//             }
//         }
//         if(!alreadyPresent) {
//             unique[index++] = arr1[i];
//         }
//     }

//     // Add elements from arr2 to unique[] only if not already added
//     for(int i = 0; i < n2; i++) {
//         bool alreadyPresent = false;
//         for(int j = 0; j < index; j++) {
//             if(unique[j] == arr2[i]) {
//                 alreadyPresent = true;
//                 break;
//             }
//         }
//         if(!alreadyPresent) {
//             unique[index++] = arr2[i];
//         }
//     }

//     // Print result
//     cout << "Combined array with unique elements: ";
//     for(int i = 0; i < index; i++) {
//         cout << unique[i] << " ";
//     }
//     cout << endl;

//     return 0;
// }

#include<iostream>
using namespace std;
void sort(int arr[], int size){
    for(int i=0; i<size; i++){
        int min_indx = i;
        for(int j=i; j<size; j++){
            if(arr[j]<arr[min_indx]) min_indx = j;
        }
        swap(arr[i],arr[min_indx]);
    }
}
int main(){
    int n1, n2;
    cout << "Enter size of 1st array: ";
    cin >> n1;
    cout << "Enter size of 2nd array: ";
    cin >> n2;

    int arr1[n1], arr2[n2];
    cout << "Enter elements of 1st array: ";
    for(int i = 0; i < n1; i++) {
        cin >> arr1[i];
    }

    cout << "Enter elements of 2nd array: ";
    for(int i = 0; i < n2; i++) {
        cin >> arr2[i];
    }

    int combine[n1+n2];
    for(int i = 0; i < n1; i++) {
         combine[i] = arr1[i];
    }
    for(int i = 0; i < n2; i++) {
        combine[i+n1] = arr2[i];
    }
    sort(combine,n1+n2);
    int final[n1+n2];
    int index =0;

    for(int i=0; i<n1+n2; i++){
        bool flag = false;
        for(int j=0; j<index; j++){
            if(combine[i]==final[j]){
                flag = true;
            }
        }
        if(flag == false){
            final[index++] = combine[i];
        }
    }

    cout << "Combined array with unique elements: ";
    for(int i = 0; i < index; i++) {
        cout << final[i] << " ";
    }
    cout << endl;

}