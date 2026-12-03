// you can't print '\' as a character
// '\0' is a null character whose Ascii value is 0
// On printing it will print nothing
// cout << "My self Priyanshu Kumar" -> also a string

// whenever you declare a char array, computer automatically increses it size by 1 and add a null character at the end (for termination).

#include<iostream>
using namespace std;

int main(){

    // 1️⃣ Character array (NOT a C-string)
    char str[] = {'a','b','c','d','e'};
    // No '\0' added automatically
    // cout << str;  ❌ Undefined Behavior

    // 2️⃣ Proper C-style string (null-terminated)
    char strr[] = {'a','b','c','d','e','\0'};
    cout << strr << endl;  // ✅ Safe

    // 3️⃣ Using double quotes → compiler adds '\0' automatically
    // Required size = length + 1
    char str1[5] = "abcd";   // ✅ 4 chars + '\0' -  ✅ correct bcoz '\0' is added my compiler
    // char str1[4] = "abcd"; // ❌ No space for '\0'

    // 4️⃣ Larger array with partial initialization
    char str2[10] = {'a','b','c','d','e','f'};
    // Remaining elements auto-initialized to '\0'

    cout << str2[5] << endl;        // f
    cout << (int)str2[6] << endl;   // 0 (null character)

    // 5️⃣ Safe manual printing
    for(int i = 0; strr[i] != '\0'; i++){
        cout << strr[i];
    }
    cout << endl;

    char str3[] = {'a','b','\0','c','d','e','\0'};
    cout << str3; // print - ab

    // ⭐️⭐️ NOTE ABOUT cin >>

// 1️⃣ cin >> variable
// - Skips leading whitespace (spaces, tabs, newline)
// - Stops reading when it encounters whitespace
// Example:
//     Input:  Priyanshu Kumar
//     cin >> name;
//     Stored: "Priyanshu"
//     (Stops at space)

// 2️⃣ cin >> str[i]  (inside a loop)
// - Reads ONE character at a time
// - Skips whitespace before each read
// - Does NOT stop permanently at space
// Example:
//     Input:  Priyanshu Kumar
//     Loop will store: P r i y a n s h u K u m a r
//     (Space is skipped, but reading continues)

// ⚠️ Important:
// When reading character-by-character using cin >> str[i],
// spaces are ignored, but input does NOT stop.
    int n = 9;
    char str4[n];

    cout << "Enter 9 characters (without spaces): ";
    for(int i = 0; i < n; i++){
        cin >> str4[i];   // Reads one character at a time
    }

    // str4 is NOT null-terminated here.
    // So printing it directly using cout << str4; is unsafe.

    str4[n] = '\0';   // Manually add null terminator

    cout << str4 << endl;  // Now safe

    }