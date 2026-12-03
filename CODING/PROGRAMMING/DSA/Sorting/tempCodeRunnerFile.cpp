
#include<iostream>
using namespace std;
// 5,8,3,1,9,2
void sort(int n, int arr[]){
    for(int i=1; i<n; i++){
        for(int j=i; j>0; j--){
            if(arr[j-1]>arr[j]) swap(arr[j-1],arr[j]);
            else break;
        }
    }
}
int main(){
    int n;
    cout << "Enter size of array : ";
    cin >> n;
    int arr[n];
    cout << "enter elements : ";
    for(int i=0; i<n; i++){
        cin >> arr[i];
    }

    for(int i=0; i<n; i++){
        cout << arr[i] << " ";
    }
    cout << endl;
    // ⭐️LOGIC
    // j=i element se start krenge and uss and usse ek pichle element ko pair samajke compare krenge taki chota element ko left m lete chalte chle 
    // ek j loop itration k baad j ->j-1 and j-1 -> j-2 ho jayega than usko compare krenge till j reach to zero than i loop ka ek itration bhe complete ho jayega.
    
    sort(n,arr);

    cout << "Sorted array : " << endl;
    for(int i=0; i<n; i++){
        cout << arr[i] << " ";
    }
}
