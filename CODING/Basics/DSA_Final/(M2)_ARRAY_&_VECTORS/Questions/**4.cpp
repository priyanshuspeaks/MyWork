// Leetcode 75 - sort colors

// Visualisation (Help): 
// [ 0s | 1s | unknown | 2s ]

// 0         i-1 | i       j-1 | j        k | k+1       n-1
// [   0s        |    1s        |   unknown   |    2s        ]

#include<iostream>
#include<vector>
#include<algorithm>
using namespace std;
// 👉M#1 : Three Pointer method or Dutch  Flag algorithm or One pass solution
void sortColors1(vector<int>& nums) {
        int n = nums.size();
        int i=0;
        int j=0;
        int k=n-1;
        while(j<=k){
            if(nums[j]==0){
                swap(nums[i],nums[j]);
                i++;
            }
            else if(nums[j]==2){
                swap(nums[k],nums[j]);
                k--;
                continue; // 👀✨bcoz after swaping for i need to recheck for the new elemnt on j index (if it has two than i have to swap that index position again).
            }
            j++;
        }
    }

// M#1 (another way): (just different style, method is the same)
void sortColors2(vector<int>& nums) {
        int i = 0;                  // boundary for 0s
        int j = 0;                  // current index
        int k = nums.size() - 1;    // boundary for 2s

        while (j <= k) {
            if (nums[j] == 0) {
                swap(nums[i], nums[j]);
                i++;
                j++;
            }
            else if (nums[j] == 1) {
                j++;
            }
            else { // nums[j] == 2
                swap(nums[j], nums[k]);
                k--;
                // j NOT incremented here
            }
        }
    }

// M#2: sum of 0s,1s and 2s:
void sortColors3(vector<int>&nums){
        int n = nums.size();
        int no0 = 0;
        int no1 = 0;
        int no2 = 0;
        for(int i=0; i<n; i++){
            if(nums[i]==0) no0++;
            else if(nums[i]==1) no1++;
            else no2++;
        }
        for(int i=0; i<n; i++){
            if(i<no0) nums[i] =0;
            else if(i<no0+no1) nums[i]=1;
            else nums[i]=2;
        }
}

int main(){
     vector<int>v;
    int n;
    cout << "Enter size of array: ";
    cin >> n;

    cout << "Enter 0,1 or 2 where 0->Red, 1->White, 2->Blue respectively: ";
    for(int i=0; i<n; i++){
        int val;
        cin >> val;
        if(val!=0 && val!=1 && val!=2){
            cout << "Invalid Input";
            return 0;
        }
        v.push_back(val);
    }

    sortColors1(v);

    //print
    for(int i=0; i<n; i++){
        cout << v[i] << " ";
    }
}



// 🙋🙋Complete Help:
/*
================ DUTCH NATIONAL FLAG (SORT COLORS) =================

Mental Model (Array Regions at ANY moment):

[ 0s | 1s | unknown | 2s ]

Index meaning:
0        i-1 | i      j-1 | j      k | k+1       n-1
[   0s       |   1s       | unknown  |    2s        ]

Pointers:
i → next position for 0
j → current index (scanner)
k → next position for 2

Rules:
- unknown region exists while j <= k
- only process the UNKNOWN region

Actions:
1) nums[j] == 0
   → swap(nums[i], nums[j])
   → i++, j++        (position resolved)

2) nums[j] == 1
   → j++             (already in correct region)

3) nums[j] == 2
   → swap(nums[j], nums[k])
   → k--             (DO NOT move j, re-check)

Key idea:
- Move j ONLY when the current index is resolved
- Re-check j if a swap brings an unknown value

====================================================
*/