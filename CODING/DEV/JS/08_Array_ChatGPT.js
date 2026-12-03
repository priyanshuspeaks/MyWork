// ⭐️⭐️⭐️ ARRAYS IN JAVASCRIPT

// ------------------------------------------------------------
// 🔹 1️⃣ Declaration & Basics
// ------------------------------------------------------------

// ✅ Declaration
let arr = [10, 21, "Priyanshu", true, 3.14];

// ✅ To print complete array
console.log(arr); // [10, 21, "Priyanshu", true, 3.14]

// ✅ Type of array
console.log(typeof arr); // "object" (In JS, arrays are special objects)

// ✅ Size (length)
console.log(arr.length); // 5

// ✅ Access element by index
console.log(arr[0]); // 10

// ✅ Update element
arr[0] = 999;
console.log(arr); // [999, 21, "Priyanshu", true, 3.14]

// ------------------------------------------------------------
// 🔹 2️⃣ Traversing the Array
// ------------------------------------------------------------

// ✅ for loop (index-based)
for (let i = 0; i < arr.length; i++) {
  console.log(arr[i]);
}

// ✅ for...of loop (value-based)
for (let value of arr) {
  console.log(value);
}

// ✅ Example: Greeting names
let names = ["Alice", "Bob", "Charlie"];
for (const name of names) {
  console.log(`Hello, ${name}!`);
}

// ------------------------------------------------------------
// 🔹 3️⃣ Insertion & Deletion
// ------------------------------------------------------------

// ✅ push() → Add elements to END
arr.push(99, 100);
console.log(arr);

// ✅ pop() → Remove element from END
arr.pop();
console.log(arr);

// ✅ unshift() → Add elements to START
arr.unshift(0);
arr.unshift(1);
console.log(arr);

// ✅ shift() → Remove element from START
arr.shift();
arr.shift();
console.log(arr);

// ⚠️ NOTE:
// - push() & pop() are FAST ✅ (no index shifting)
// - unshift() & shift() are SLOW ⚠️ (shift all elements to update indexes)


// ------------------------------------------------------------
// 🔹 4️⃣ Mutability of Arrays
// ------------------------------------------------------------

// ✅ Arrays are MUTABLE — you can change elements freely
arr[0] = "changed";
console.log(arr);

// ------------------------------------------------------------
// 🔹 5️⃣ const Arrays (Important Concept)
// ------------------------------------------------------------

// ⭐ You can’t reassign the array itself, but can modify its contents.
const nums = [1, 2, 3];

// nums = [4,5,6]; ❌ Error (Address in memory changes → not allowed)
nums.push(4); // ✅ Allowed
nums[0] = 10; // ✅ Allowed
console.log(nums); // [10, 2, 3, 4]

// 💡 WHY?
// - 'const' prevents reassignment (address change)
// - But the array’s content in that address is still mutable


// ------------------------------------------------------------
// 🔹 6️⃣ Copy by Reference
// ------------------------------------------------------------

let arrA = [1, 2, 3];
let arrB = arrA; // Reference copy → both point to SAME memory address

arrB.push(99);
arrB[0] = "start";

console.log(arrA); // ["start", 2, 3, 99]
console.log(arrB); // ["start", 2, 3, 99]

// 💡 Both change together because they share the same reference


// ------------------------------------------------------------
// 🔹 7️⃣ Creating an Independent Copy
// ------------------------------------------------------------

// ✅ Use slice() or spread operator to clone
let original = [10, 20, 30];
let copy1 = original.slice();   // Shallow copy
let copy2 = [...original];      // Spread copy

copy1.push(99);
copy2[0] = 111;

console.log(original); // [10, 20, 30]
console.log(copy1);    // [10, 20, 30, 99]
console.log(copy2);    // [111, 20, 30]

// 💡 These methods break reference linking (independent copies)


// ------------------------------------------------------------
// 🔹 8️⃣ Array Nature Summary
// ------------------------------------------------------------
//
// ➤ Arrays in JS are Objects under the hood
// ➤ Mutable → can modify content
// ➤ Dynamic → can change size anytime
// ➤ Index-based → first index = 0
// ➤ Supports mixed data types
//
// ------------------------------------------------------------
// ⚡ QUICK RECAP
// ------------------------------------------------------------
//
// Declaration       → let arr = [10,20,"Hi"];
// Access element    → arr[0]
// Length            → arr.length
// Insert at end     → arr.push(x)
// Delete from end   → arr.pop()
// Insert at start   → arr.unshift(x)
// Delete from start → arr.shift()
// Update element    → arr[i] = newVal
// Loop values       → for...of / forEach()
// Copy by reference → arr2 = arr
// Clone array       → arr2 = [...arr] or arr.slice()
// Type              → typeof arr → "object"
// ------------------------------------------------------------