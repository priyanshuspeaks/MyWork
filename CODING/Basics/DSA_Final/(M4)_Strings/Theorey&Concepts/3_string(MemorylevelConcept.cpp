/*
========================================================
⭐⭐⭐ COMPLETE REVISION — String Literal vs char[] vs std::string
(Simple + Clear + Memory Based Understanding)
========================================================


1️⃣ STRING LITERAL  →  "Hello"

Example:
    "Hello"

✔ Written directly inside double quotes.
✔ Type = const char*
✔ Stored in READ-ONLY memory.
✔ Automatically ends with '\0'.
✔ Cannot be modified.

What does const char* mean?
    - char*  → pointer to character
    - const  → cannot modify the data
So string literal gives the address of first character,
but you are NOT allowed to change it.

Memory (Read-Only Section):

Address → 1000
           ↓
        +---+---+---+---+---+---+
        | H | e | l | l | o | \0|
        +---+---+---+---+---+---+

You only receive pointer to address 1000.

Trying to modify it:
    char* p = "Hello";
    p[0] = 'Y';   // ❌ Undefined Behavior (Wrong)

--------------------------------------------------------


2️⃣ char arr[] = "Hello"

Example:
    char arr[] = "Hello";

✔ A new array is created in STACK memory.
✔ Contents of literal are COPIED into it.
✔ Now it is writable.
✔ '\0' is also stored automatically.

Memory (Stack):

arr →
+---+---+---+---+---+---+
| H | e | l | l | o | \0|
+---+---+---+---+---+---+

Modification allowed:
    arr[0] = 'Y';   // ✅ Works fine


Difference from literal:
    Literal → read-only
    char[]  → writable copy

--------------------------------------------------------


3️⃣ std::string

Example:
    string s = "Hello";

✔ "Hello" (const char*) is used to create a string object.
✔ std::string manages memory internally.
✔ You can modify, append, resize, etc.
✔ Much safer and more powerful.

Conceptual Memory View:

Stack:
+-------------+
| string obj  |
+-------------+
        ↓
Heap (managed internally):
+---+---+---+---+---+---+
| H | e | l | l | o | \0|
+---+---+---+---+---+---+

You don't manually handle memory.
The string class does it for you.

--------------------------------------------------------


🔥 IMPORTANT DOUBT — Why this fails?

    "Myself" + " "

Both are:
    const char*

C++ sees:
    pointer + pointer

There is NO operator+ defined for two raw pointers. 
(Means c++ dont know how to add two pointer). So ❌ Compilation Error.

Important:
    C++ does NOT automatically concatenate C-style strings.

--------------------------------------------------------


✅ Why this works:

    string s1 = "Priyanshu";
    string s2 = "Kumar";

    s1 = "Myself " + s1 + " " + s2;

Because:
    const char* + string  → allowed

C++ has overloaded operator+ for:
    string + string
    const char* + string
    string + const char*

So once ONE operand is std::string,
concatenation works.

--------------------------------------------------------


💡 Fully Safe & Clear Version:

    s1 = string("Myself") + " " + s1 + " " + s2;

Now first operand is std::string.
Everything becomes string concatenation.

--------------------------------------------------------

🧠 GOLDEN RULE

For + concatenation to work:
    At least ONE operand must be std::string.

If both are const char* → ❌ error
If one is std::string → ✅ works

--------------------------------------------------------

🧠 QUICK SUMMARY TABLE

Expression              | Type          | Works?
--------------------------------------------------
"Hello"                 | const char*   | —
char arr[] = "Hello"    | char[]        | ✅
string s = "Hello"      | std::string   | ✅
"A" + "B"               | const char*   | ❌
"A" + s                 | mixed         | ✅


========================================================
FINAL UNDERSTANDING

"Hello"     → just address to read-only memory
char[]      → writable copy in stack
std::string → smart C++ object managing memory

========================================================
END OF REVISION BLOCK
========================================================
*/