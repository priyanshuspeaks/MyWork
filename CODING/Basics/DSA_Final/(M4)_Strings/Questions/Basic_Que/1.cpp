// Input a string of length n and count all the vowels in the string

#include<iostream>
#include<string>
using namespace std;
int main(){
    int n;
    cout << "Enter size of string";
    cin >> n;
    
    // ⭐️Even though you typed continuously (without spaces), characters are already stored separately in the buffer.
    char str[n];
    for(int i=0; i<n; i++){
        cin >> str[i];
    }

    int count =0;

    for(int i=0; i<n; i++){
        if(str[i]=='a' || str[i]=='e' || str[i]=='i' || str[i]=='o' || str[i]=='u' || str[i]=='A' || str[i]=='E' || str[i]=='I' || str[i]=='O' || str[i]=='U'){
            count++;
        }
    }
    cout << "No. of vowels present is " << count;
}