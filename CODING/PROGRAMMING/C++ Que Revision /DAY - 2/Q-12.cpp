#include<iostream>
using namespace std;
int main(){
    string str1, str2;
    cout << "Enter 1st string : ";
    getline(cin,str1);
    cout << "Enter 2nd string : ";
    getline(cin,str2);
    int size1 = str1.size(), size2= str2.size();
    if(size1!=size2){
        cout << "Strings not equal";
        return 0;
    }
    else{ 
        bool flag = true;
        for(int i=0; i<size1; i++){
        if(str1[i]!=str2[i]) flag = false;
    }
    if(flag==false) cout << "String are not equal";
    else cout << "String are equal";
    }
    
    
}