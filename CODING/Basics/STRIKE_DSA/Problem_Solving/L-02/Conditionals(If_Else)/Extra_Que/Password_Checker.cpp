// Example 1: User enter password Until its Correct

#include<iostream>
using namespace std;

int main(){
    int password;
    int correct_password = 92989451;

    cout << "\nHey, Welocome to Instagram :)\n\n" << "Enter your Password: ";
    cin >> password;

    while(password!=correct_password){
        cout << "\nWrong password :(\n" << "Enter password again: ";
        cin >> password;
    }
    cout << "\nAccess granted!\nGo explore the World :)";
}