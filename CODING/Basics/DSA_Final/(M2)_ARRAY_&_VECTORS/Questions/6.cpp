#include<iostream>
#include<vector>
#include<algorithm>
using namespace std;

    void sortColors(vector<int>& nums) {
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
                continue; // bcoz after swaping for i need to recheck for the new elemnt on j index (if it has two than i have to swap that index position again).
            }
            j++;
        }
    }

int main(){

}