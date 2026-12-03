// Given a string, return the word that is occuring most number of times in the sentence.
// ✨🌟very imp logic building
#include<iostream>
#include<algorithm>
#include<sstream>
using namespace std;
int main(){
    // eg: My name is Priyanshu. My passion is coding and music.
    string str;
    cout << "Enter a string: ";
    getline(cin,str);
    stringstream ss(str);
    string temp;

    vector<string>v;
    
    while(ss>>temp){
        v.push_back(temp);
    }

    sort(v.begin(),v.end());

    // After sorting - My My Priyanshu. and coding is is music. name passion

    int maxCount = 1;
    int count = 1; // koi bhe word ek bar to ayega he (index i wala khud ek bar he h aur i-1 bhe equal h to 2 hojayega)
    for(int i=1; i<v.size(); i++){
        if(v[i]==v[i-1]) count++;
        else count = 1; // count reset to 1 kyuki pichla same nhi tha mtlb current new h
        if(maxCount<count) maxCount = count;
    }

    count = 1;
    
    // ✨✨count jaise he maxCount k equal hoga whi index ka word most occuring wala h. Aur aage jab bhe phir se count maxCount k equal hoga to agla most occuring nhe milta jayega.
    // In short jo bhe word maxCount times aa rha h wo humara result hoga. (As vector is sorted )
    for(int i=1; i<v.size(); i++){
        if(v[i]==v[i-1]) count++;
        else count =1;
        if(count==maxCount) cout << v[i] << " -> " << maxCount << endl;
    }

}