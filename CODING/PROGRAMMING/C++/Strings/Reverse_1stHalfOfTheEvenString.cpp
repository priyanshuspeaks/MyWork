// Input string of even length and reverse the first half of the string
#include<iostream>
using namespace std;
int main(){
    string str = "Priyansh";
    int n = str.length();
    int i=0, j=n/2-1-i;
    while(i<j){ 
        int temp = str[i];
        str[i] = str[j];
        str[j] = temp;
        i++;
        j--;
    }
    cout <<str << endl;

// M#2 :⭐️⭐️
    reverse(str.begin(),str.begin()+n/2); // 🌟here n is position not index
    cout << str;
}