// (Q-1) : what are Parameters and Arguments in a function?? 
// Ans  : 
// Parameters → variables in the function definition
// Arguments → actual values you pass while calling the function

// (Q-2) : what are function Declaration and Definition

#include<iostream>
using namespace std;

// 🟩 FUNCTION DECLARATION (also called a prototype)
// Says: "A function named 'greet' exists, takes a string, and returns nothing"
void greet(string name); // ← 'name' is a **parameter** here

int main() {
    // 🟦 FUNCTION CALL
    // We are calling greet() and passing a real value "Alice"
    // → "Alice" is an **argument**
    greet("Alice"); // ← "Alice" is the **argument**
    
    return 0;
}

// 🟥 FUNCTION DEFINITION
// This is where we write what the function actually does
void greet(string name) { // ← 'name' is again a **parameter**
    cout << "Hello, " << name << "!" << endl;
}