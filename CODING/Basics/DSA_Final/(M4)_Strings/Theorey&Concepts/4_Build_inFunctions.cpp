// =======================================================
// 🔥 C++ String Built-in Functions
// =======================================================

#include<iostream>
#include<string>
#include<algorithm>   // for reverse() and sort()
using namespace std;

int main(){

    // ===================================================
    // 1️⃣ To find length → str.size() / str.length()
    // ===================================================
    string str = "My self Priyanshu Kumar";
    cout << str.size() << endl; 
    // Index range: 0 to str.size()-1
    // Note: Does NOT count '\0' (unlike C-style strings)

    // ===================================================
    // 2️⃣ To push or pop a single character → push_back(), pop_back()
    // ===================================================
    string str1 = "abcd";

    str1.push_back('e');
    str1.push_back('f');
    cout << str1 << endl;

    str1.pop_back();
    str1.pop_back();
    cout << str1 << endl;

    // ===================================================
    // 3️⃣ To add a string into another string → (+ operator)
    // ===================================================
    string s1 = "Priyanshu";
    string s2 = "Kumar";

    cout << s1 + " " + s2 << endl;

    s1 = string("Myself ") + s1 + " " + s2; 
    // ❌ "Myself" + " " + s1 + " " + s2; (Not allowed directly)
    cout << s1 << endl;

    string st1 = "abcd";
    st1 = st1 + 'e';
    cout << st1 << endl;

    // ===================================================
    // 4️⃣ To reverse a string → reverse(str.begin(), str.end())
    // ===================================================
    string strr = "priyanshu kumar";
    reverse(strr.begin(), strr.end());
    cout << strr << endl;

    // ===================================================
    // 5️⃣ To reverse a specific part
    // ===================================================
    string strr1 = "abcdef";

    // Method 1:
    reverse(strr1.begin()+1, strr1.end()-2);
    cout << strr1 << endl;

    // Method 2:
    reverse(strr1.begin()+1, strr1.begin()+4); 
    // Remember: second iterator is exclusive
    cout << strr1 << endl;

    // ===================================================
    // 6️⃣ To extract/print substring → str.substr(index, length)
    // ===================================================
    cout << strr1.substr(2) << endl;      // from index 2 to end
    cout << strr1.substr(1,4) << endl;    // 4 characters from index 1

    // ===================================================
    // 7️⃣ To convert int → string : to_string()
    // ===================================================
    int n = 123;
    string strrr = to_string(n);
    // ❌ (string)n  → Typecasting not valid
    cout << strrr << endl;

    // ===================================================
    // 8️⃣ To convert string → int : stoi()
    // ===================================================
    string stt1 = "94824947";
    int x = stoi(stt1);
    cout << x + 1 << endl;
    // ⭐️⭐️NOTE: whenever you convert a string to int or long long, the leading zeros are ignored automatically.
    // eg: '009201' -> 9201

    // ===================================================
    // 9️⃣ To convert string → long long : stoll()
    // ===================================================
    string stt2 = "948238347899999997";
    long long y = stoll(stt2);
    cout << y + 1 << endl;

    // ===================================================
    // 🔟 To sort a string (ASCII order) → sort()
    // ===================================================
    sort(str.begin(), str.end());
    cout << str << endl;

}