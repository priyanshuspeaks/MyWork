// ⭐️⭐️⭐️ SORTING IN JAVASCRIPT — sort() & reverse()
// ------------------------------------------------------------
// 🔹 1️⃣ sort() — Basic Concept
// ------------------------------------------------------------
// ➤ sort() rearranges array elements in ascending (alphabetical) order BY DEFAULT.
// ➤ BUT it does this by converting elements to STRINGS and comparing ASCII values,
//    NOT actual numeric or logical comparison.


// ✅ Example 1 — String Sorting (Default behavior)
const name1 = ["Alice", "Charlie", "Bob"];
name1.sort();
console.log(name1); 
// Output: ["Alice", "Bob", "Charlie"]
// ✅ Works fine → strings are compared alphabetically (based on Unicode/ASCII order)


// ✅ Example 2 — Case Sensitivity (Capital letters come first)
const name2 = ["Alice", "Charlie", "Bob", "alice", "Zebra"];
name2.sort();
console.log(name2);
// Output: ["Alice", "Bob", "Charlie", "Zebra", "alice"]

// ⚠️ WHY?
// - Uppercase letters (A–Z) have ASCII values 65–90
// - Lowercase letters (a–z) have ASCII values 97–122
// Hence, all capitalized words appear BEFORE lowercase ones.


// ------------------------------------------------------------
// 🔹 2️⃣ reverse() — Reverse the Array
// ------------------------------------------------------------
// ➤ Reverses the array order (does NOT sort automatically)

name2.reverse();
console.log(name2);
// Output: ["alice", "Zebra", "Charlie", "Bob", "Alice"]


// ------------------------------------------------------------
// 🔹 3️⃣ Sorting in DESCENDING Order
// ------------------------------------------------------------
// ✅ Trick: Combine sort() + reverse()
name1.sort();     // Ascending
name1.reverse();  // Reverse → Descending
console.log(name1);
// Output: ["Charlie", "Bob", "Alice"]


// ------------------------------------------------------------
// 🔹 4️⃣ ⚠️ Problem: sort() is NOT suitable for numbers!
// ------------------------------------------------------------

let numbers = [100, 2, 5, 25, 1];
numbers.sort();
console.log(numbers);
// Output: [1, 100, 2, 25, 5] ❌ (WRONG!)

// ⚠️ WHY WRONG?
// Because sort() converts numbers to strings:
// "100", "2", "25", "5", "1"
// Then compares them character by character based on ASCII codes.
// So "100" < "2" because "1" (49) comes before "2" (50).


// ------------------------------------------------------------
// 🔹 5️⃣ ✅ Correct Way to Sort Numbers (Ascending)
// ------------------------------------------------------------

const arrNum = [10, 41, 20, 51, 21, 99, 77];

// ✅ Use a Compare Function:
arrNum.sort((a, b) => a - b);
console.log(arrNum); 
// Output: [10, 20, 21, 41, 51, 77, 99]

// 💡 HOW IT WORKS:
// sort((a, b) => a - b)
//
// → For every pair (a, b):
// - If result < 0 → keep a before b (correct order)
// - If result > 0 → swap a and b (wrong order → fix it)
// - If result = 0 → leave as is
//
// Example: [41, 20]
//  a - b → 41 - 20 = +21 → swap → [20, 41]


// ------------------------------------------------------------
// 🔹 6️⃣ ✅ Sort Numbers in DESCENDING Order
// ------------------------------------------------------------

arrNum.sort((a, b) => b - a);
console.log(arrNum); 
// Output: [99, 77, 51, 41, 21, 20, 10]


// ------------------------------------------------------------
// 🔹 7️⃣ Sorting Mixed Arrays (Advanced Tip)
// ------------------------------------------------------------
// When array contains mixed types (strings, numbers, etc.),
// JS converts all to strings and compares ASCII-wise → results unpredictable!

const mixed = [100, "Banana", "apple", 5, "Zebra"];
mixed.sort();
console.log(mixed);
// Output: [100, 5, "Banana", "Zebra", "apple"] ❌
// (Unreliable for mixed data types)


// ------------------------------------------------------------
// 🔹 8️⃣ Custom Sorting (Practical Example)
// ------------------------------------------------------------

// ✅ Sort strings ignoring case (convert to lowercase before comparing)
const fruits = ["Banana", "apple", "Orange", "grape"];
fruits.sort((a, b) => a.toLowerCase().localeCompare(b.toLowerCase()));
console.log(fruits);
// Output: ["apple", "Banana", "grape", "Orange"]

// ✅ Sort objects by property (e.g., age)
const users = [
  { name: "Priyanshu", age: 22 },
  { name: "Aarav", age: 19 },
  { name: "Riya", age: 25 },
];

users.sort((a, b) => a.age - b.age);
console.log(users);
// Output: [{Aarav:19}, {Priyanshu:22}, {Riya:25}]


// ------------------------------------------------------------
// ⚡ Quick Recap
// ------------------------------------------------------------
//
// sort()              → Converts to string, compares by ASCII
// reverse()           → Reverses array order
// sort() + reverse()  → Descending (string)
// sort((a,b)=>a-b)    → Ascending (numbers)
// sort((a,b)=>b-a)    → Descending (numbers)
// localeCompare()     → Compare strings alphabetically (case-insensitive)
// Arrays are MUTABLE  → sort() & reverse() modify the original array!
//
// ------------------------------------------------------------