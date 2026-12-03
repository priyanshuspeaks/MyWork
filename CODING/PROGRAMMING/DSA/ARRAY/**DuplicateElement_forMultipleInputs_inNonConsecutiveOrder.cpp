#include<iostream>
using namespace std;

int main(){
    int n;
    cout << "Enter size of array : ";
    cin >> n;

    int arr[n];
    for(int i=0; i<n; i++){
        cin >> arr[i];
    }

    int alreadyPrinted[n];   // Array to store already printed duplicates (so that we can match it with arr[i] in every step that did we face the duplicate element earlier ?)
    int printedCount = 0;    // how many numbers have been stored

    for(int i=0; i<n; i++){
        for(int j=i+1; j<n; j++){
            if(arr[i] == arr[j]) {

                // Check if already printed
                bool isAlreadyPrinted = false;
                for(int k=0; k<printedCount; k++){
                    if(alreadyPrinted[k] == arr[i]) {
                        isAlreadyPrinted = true;
                        break;
                    }
                }

                // If not already printed, print and store
                if(!isAlreadyPrinted){
                    cout << arr[i] << " ";
                    alreadyPrinted[printedCount] = arr[i];
                    printedCount++;
                }

                break;  // no need to check further j's for this i
            }
        }
    }

    return 0;
}


// 👉⭐️⭐️ MY Solution - completely done by myself

#include<iostream>
using namespace std;

int main(){
    int n;
    cout << "Enter size of array : ";
    cin >> n;

    int arr[n];
    cout << "Enter elements in array : ";
    for(int i=0; i<n; i++){
        cin >> arr[i];
    }

    int duplicate[n]; // Array to store duplicate elements
    int m = 0; // for indexing of my duplicate[] array

    for(int i=0; i<n; i++){
        for(int j=i+1; j<n; j++){
            bool found = false;

            // Check if a duplicate is found
            if(arr[i] == arr[j]){
                // Check if this duplicate was already added earlier in the array or not
                for(int k=0; k<m; k++){
                    if(duplicate[k] == arr[i]){
                        found = true;
                        break; // No need to check further
                    }
                }

                // If not already added, add to duplicate array
                if(found == false){
                    duplicate[m] = arr[i];
                    m++; // Increase the count of found duplicates to maintain the index in my dupliacte[] array
                }
            }
        }
    }

    // Print all found duplicate/repeated elements
    for(int i=0; i<m; i++){
        cout << duplicate[i] << " ";
    }
}