// 📌 JVM MEMORY MODEL — COMPLETE REVISION (WITH INTERNALS)

// ==========================================================
// 🔹 STORAGE SUMMARY (MUST REMEMBER)
// ==========================================================

// Item                     | Stored In
// -------------------------|----------------------------------
// Static variables         | Heap (inside Class object)
// Non-static variables     | Heap (inside object)
// Methods (static + non)   | Metaspace
// Class metadata           | Metaspace
// Local variables          | Stack


// ==========================================================
// 🔹 INTERNAL ARCHITECTURE
// ==========================================================

// When class loads:

// 1. Metaspace:
//    - Stores class metadata:
//      → method definitions
//      → field structure
//      → bytecode
//    - Only ONE copy (class-level definition)

// 2. Heap:
//    - JVM creates Class object (java.lang.Class)
//    - Static variables stored here (shared)

// 3. Stack:
//    - Method calls
//    - Local variables
//    - Execution flow


// ==========================================================
// 🔹 MEMORY FLOW EXAMPLE
// ==========================================================

// class A {
//     static int s = 10; // stored in Class object (Heap)
//     int x = 5;         // stored in each object (Heap)

//     void show() { }    // stored in Metaspace
// }


// Execution:

// A a1 = new A(); // creates object1 in Heap
// A a2 = new A(); // creates object2 in Heap


// ==========================================================
// 🔹 ACTUAL MEMORY STRUCTURE
// ==========================================================

// Metaspace:
//   Class A metadata
//     → method show()
//     → structure of s and x

// Heap:
//   Class Object (A.class)
//     → s = 10   (ONE shared copy)

//   Object a1:
//     → x = 5

//   Object a2:
//     → x = 5


// ==========================================================
// 🔹 WHY THIS DESIGN EXISTS
// ==========================================================

// ✔ Static variables:
//   → represent class-level data
//   → same for all objects
//   → stored once → memory efficient

// ✔ Non-static variables:
//   → represent object-specific data
//   → each object must have its own copy

// ✔ Methods:
//   → behavior is same for all objects
//   → no need to duplicate → stored once in Metaspace

// ✔ Class metadata:
//   → structure must be known before execution
//   → stored separately for fast access

// ✔ Local variables:
//   → temporary, method-specific
//   → stored in Stack for fast push/pop execution


// ==========================================================
// 🔹 CORE DIFFERENCE (IMPORTANT)
// ==========================================================

// Class Object:
//   → created once when class loads
//   → holds static data
//   → shared across all objects

// Normal Object:
//   → created using new
//   → holds instance data
//   → separate for each object


// ==========================================================
// 🔹 BEHAVIOR DEMO
// ==========================================================

// A.s = 100;     // affects ALL objects

// a1.x = 50;     // affects only a1
// a2.x = 5;      // unchanged


// ==========================================================
// 🧠 FINAL MEMORY RULE
// ==========================================================

// Data:
//   Static → one copy (class-level)
//   Non-static → many copies (object-level)

// Execution:
//   Stack → runs code
//   Heap → stores data
//   Metaspace → stores structure


// ==========================================================
// 🧠 ONE-LINE MEMORY TRICK
// ==========================================================

// "Metaspace = structure
//  Heap = data
//  Stack = execution"