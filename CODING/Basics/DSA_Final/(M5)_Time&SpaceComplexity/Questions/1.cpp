// Find the duplicate elemnt in the array if it contains 1 to n elemnts in any order with one duplicate present:

#include<iostream>
#include<vector>
using namespace std;

// M#1: 
int findDuplicate1(vector<int>&v){
    int n = v.size();
    vector<int>check(n);
    for(int i=0; i<n; i++){
        if(check[v[i]]==0) check[v[i]]++;
        else if (check[v[i]]==1) return v[i];
    }
    return -1;
}

// M#2:
int findDuplicate2(vector<int>&v){
    int n = v.size()-1;
    int sum = n*(n+1)/2;
    int vsum = 0;
    for(int i=0; i<v.size(); i++){
        vsum+=v[i];
    }
    return vsum - sum;
}

// M#3: 
int findDuplicate3(vector<int>&v){
    int n = v.size();
    for(int i=0; i<n-1; i++){
        for(int j= i+1; j<n; j++){
            if(v[i]==v[j]) return v[i];
        }
    }
    return -1;
}

int main(){
    int n;
    cout << "Enter size of array: ";
    cin >> n;
    vector<int>v(n);

    cout << "Enter elemnts in array : ";
    for(int i=0; i<n; i++){
        cin >> v[i];
    }

    int duplicate = findDuplicate2(v);
    if(duplicate==0) cout << "No duplicate element found";
    else cout << "Duplicate elemnt is " << duplicate;
}