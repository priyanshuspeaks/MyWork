// Next Permutation
#include<iostream>
#include<vector>
#include<algorithm>
using namespace std;
int nextbig(vector<int>&v, int element, int index){
    int n= v.size();
    int i=n-1;
    while(i>index){
        if(v[i]>element) return i;
        i--;
    }
    return 0;
}

int main(){
    vector<int>v;
    cout << "Enter size of vector: ";
    int n;
    cin >> n;

    cout << "Enter elements :";
    for(int i=0; i<n; i++){
        int val;
        cin >> val;
        v.push_back(val);
    }

    // To find pivot elemnt and swap it with the next larger elemnt on the right side array part of the pivot elemnt
    int i = n-1;
    int index =0;
    while(i>0){
        if(v[i-1]<v[i]){
           index = nextbig(v,v[i-1],i-1);
           swap(v[i-1],v[index]);
           index = i;
           break;
        }
        i--;
    }

    // Reversing the remainng part after the pivot elemnt
    // If no pivot element found still it will reverse the entire array which is required.
    i = index;
    int j=n-1;

    while(i<j){
        swap(v[i],v[j]);
        i++;
        j--;
    }

    //print
    for(int i=0; i<n;i++){
        cout << v[i] << " ";
    }

}



/*
================ NEXT PERMUTATION – QUICK REVISION =================

Goal:
- Rearrange the array to the NEXT lexicographically bigger permutation
- Use SAME elements
- If no bigger permutation exists → return smallest (sorted ascending)

Key Idea:
- Treat array as a NUMBER
- Find the NEXT slightly bigger number using same digits

Mental Model:
- Bigger change on LEFT increases number more
- So try to increase from the RIGHT (smallest possible change)

Steps (INTUITION, not brute force):

1) Find first index from RIGHT where:
      nums[i] < nums[i+1]
   → this is the place we can INCREASE (pivot)

2) From the RIGHT side of pivot:
   - Find the SMALLEST element > nums[i]
   - Swap it with nums[i]
   → this makes number just bigger

3) Right part after pivot is in DECREASING order
   - To make number MINIMUM after increase
   - Reverse the right part (decreasing → increasing)

Edge Case:
- If array is fully decreasing (e.g. 4321)
  → no next permutation
  → reverse whole array → smallest order (1234)

Example:
  2431
  pivot = 2
  swap with 3 → 3421
  reverse suffix → 3124  (ANSWER)

One-Line Memory:
👉 "Increase from the right as little as possible, then minimize the rest."

===============================================================
*/