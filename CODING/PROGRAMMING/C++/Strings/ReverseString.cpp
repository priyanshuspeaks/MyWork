#include<iostream>
using namespace std;
int main(){
// M#1 :
    string str = "priyanshu";
    int n = str.size();
    int i = 0, j= n-1-i;
    while(i<j){
        int temp = str[i];
        str[i] = str[j];
        str[j] = temp;
        i++;
        j--;
    }
    cout << str <<endl;

// M#2 :⭐️⭐️ 
        reverse (str.begin(), str.end());
    cout << str;
}