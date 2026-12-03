// Merge two sorted arary (without sorting saprately, just fill directly in sorted way)
#include<iostream>
#include<vector>
#include<algorithm>
using namespace std;
int main(){
    vector<int>v1 = {1,3,5,7,9,11};
    vector<int>v2 = {2,4,6,8,10};
    int n1 = v1.size();
    int n2 = v2.size();

    vector<int>v(n1+n2);
    // Taking 3 pointers
    int i=0; // It points to vector v
    int j=0; // points to vector v1
    int k=0; // points to vector v2

    while(j<n1 && k<n2){ // to prevent j and k pointer to go beyond the limit of vector v1 and v2  (bcoz as any of the index goes out of bound than compasion will not perform and get error ) ✅ We use && because we must access both arrays safely.  ❌ Using || allows one array to be invalid → causes out-of-bounds access.
        if(v1[j]<v2[k]){
            v[i] = v1[j];
            i++;
            j++;
        }
        else {
            v[i] = v2[k];
            i++;
            k++;
        }
    }

    // we need another two loop bcoz of these two reasons:
    // (1) j reaches n1 first (v1 exhausted) in any itration before the k than some elemnts of v2 will not be able to copy to v vector
    // (2) ifany of n1 (v1.size) or n2 (v2.size) is zero than elemnts of v1 or v2 respectively will leftover to copy to v vector .

    // Loop 2 — copy leftovers from first array
    while(j<n1){
        v[i]=v1[j];
        i++;
        j++;
    }

    // Loop 3 — copy leftovers from second array
    while(k<n2){
        v[i]=v2[k];
        i++;
        k++;
    }

    //print
    for(int i=0; i<n1+n2; i++){
        cout << v[i] << " ";
    }
}