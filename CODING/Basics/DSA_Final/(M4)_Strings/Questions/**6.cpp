// LC - 14
// To find common prefix that is common in every string of the vector string 

// vector of string is sort as:
// first arranged on the forst chracter of each string
// if first char of few string is same than it match till inside until a character is different and the on the basis of first difference char sorting is done between those string
// if few char are matching between two or more string than string which end first (length chota) will get position first in those string.
#include<iostream>
#include<vector>
#include<string>
#include<algorithm>
using namespace std;

// M#1: best as TC is O(n × m)
string longestCommonPrefix1(vector<string>& strs) {
        int n = strs.size();

        string str = "";
        for(int i=0; i<strs[0].size(); i++){
            char firstStrChar = strs[0][i];
            for(int j=1; j<n; j++){
                if(i >= strs[j].size() || strs[j][i]!=firstStrChar){ // i >= strs[j].size() if my current index of first string is greater than any of the next string current index then it will be out of bound so no need to check further.
                    return str;
                }
            }
            str.push_back(firstStrChar);
        }
        return str;
    }

// M#2 : Not best as TC is O(n log n + m)
    string longestCommonPrefix2(vector<string>&strs){
        int n = strs.size();
        sort(strs.begin(),strs.end());
      
        string str = "";
    
        for(int i=0; i<strs[0].size(); i++){
            if(strs[0][i]!=strs[n-1][i]){
                return str;
            }
            str.push_back(strs[0][i]);
        }
        return str;
    }
int main(){
    vector<string>Vstr = {"flower","flow","flight"};
    cout << longestCommonPrefix1(Vstr);
}