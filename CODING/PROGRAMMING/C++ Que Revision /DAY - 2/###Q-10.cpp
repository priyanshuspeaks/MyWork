#include<iostream>
using namespace std;

int main() {
    string str;
    cout << "Enter a string with only alphabets : ";
    getline(cin, str);

    int size = str.size();
    int countV = 0, countC = 0;

    for (int i = 0; i < size; i++) {
        char ch = tolower(str[i]);  // handle uppercase too
        if ((ch >= 'a' && ch <= 'z')) {  // check only alphabets
            if (ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u')
                countV++;
            else
                countC++;
        }
    }

    cout << "Vowels in string are " << countV << endl;
    cout << "Consonants are " << countC;
}