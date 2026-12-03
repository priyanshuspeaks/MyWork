#include<iostream>
using namespace std;
int main(){
    string str = "Priyanshu";
    cout << str.length(); // To calculate the length of string
    //⭐️ OR str.size()

    //⭐️NOTE: Actual size of the array is 10 and not 9 bcoz '\0' is also added at the end of the string which is called Null Character whose Ascii value is 0.
    cout << str[9]; // ⭐️ null character is nothing so printing it will get nothing
}