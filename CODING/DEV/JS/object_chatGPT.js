// ⭐️⭐️⭐️ OBJECTS IN JAVASCRIPT

// ------------------------------------------------------------
// 🔹 1️⃣ What is an Object?
// ------------------------------------------------------------
// ✨ An Object is a collection of key–value pairs.
// Each key is a string (or symbol), and each value can be any data type.
// Each pair is called a "property".

const user = {
    name: "Priyanshu",
    age: 20,
    email_id: "priyanshu.speaks17@gmail.com",
    amount: 326,
    "home address": "Birpur"
  };
  
  // ------------------------------------------------------------
  // 🔹 2️⃣ Accessing Object Properties
  // ------------------------------------------------------------
  console.log(user);
  console.log(typeof user); // "object"
  
  // ✅ Dot Notation (When property name is known and has no spaces)
  console.log(user.name); // "Priyanshu"
  
  // ✅ Bracket Notation (Always treats key as a string)
  console.log(user["age"]); // 20
  console.log(user["home address"]); // "Birpur"
  
  // 💡 Use Case of [ ]: when key name is dynamic or contains space
  let key = "email_id";
  console.log(user[key]);      // ✅ works (dynamic key)
  console.log(user.key);       // ❌ undefined (literal key "key")
  
  
  // ------------------------------------------------------------
  // 🔹 3️⃣ Adding, Updating, and Deleting Properties
  // ------------------------------------------------------------
  
  // Add a new property
  user.aadhar = 1234;
  
  // Update existing property
  user.amount = 32000;
  
  // Delete property
  delete user.email_id;
  
  console.log(user);
  
  
  // ------------------------------------------------------------
  // 🔹 4️⃣ Objects are Stored by Reference
  // ------------------------------------------------------------
  // ➤ When you assign one object to another, both point to the same memory address.
  
  const user2 = user; // user2 and user reference the same object
  user2.name = "Alex";
  console.log(user.name); // "Alex" (both changed because same reference)
  
  
  // ------------------------------------------------------------
  // 🔹 5️⃣ Common Object Utility Methods
  // ------------------------------------------------------------
  
  // 1️⃣ Object.keys(obj)   → returns array of keys
  console.log(Object.keys(user2));
  
  // 2️⃣ Object.values(obj) → returns array of values
  console.log(Object.values(user2));
  
  // 3️⃣ Object.entries(obj) → returns array of [key, value] pairs
  console.log(Object.entries(user2));
  
  
  // ------------------------------------------------------------
  // 🔹 6️⃣ Object Destructuring
  // ------------------------------------------------------------
  // ➤ Extract properties from object into individual variables.
  
  const user3 = { name: "Priyanshu", age: 20, city: "Delhi" };
  
  // Basic Destructuring
  const { name, age } = user3;
  console.log(name); // Priyanshu
  console.log(age);  // 20
  
  // Destructuring with Renaming
  const { city: hometown } = user3;
  console.log(hometown); // Delhi
  
  
  // ------------------------------------------------------------
  // 🔹 7️⃣ Looping Over Objects
  // ------------------------------------------------------------
  
  // ⚠️ for...in → iterates over keys (not recommended for arrays)
  for (let key in user) {
    console.log(key, user[key]);
  }
  
  // ✅ for...of → used with Object.keys() or Object.entries()
  for (let key of Object.keys(user)) {
    console.log(key); // keys only
  }
  
  for (let pair of Object.entries(user)) {
    console.log(pair); // each entry as [key, value]
  }
  
  // ✅ Using array destructuring for cleaner output:
  for (let [key, value] of Object.entries(user)) {
    console.log(key, value);
  }
  
  
  // ------------------------------------------------------------
  // 🔹 8️⃣ Functions vs Methods
  // ------------------------------------------------------------
  // 🔸 Function → standalone block of code
  // 🔸 Method → function stored as a property inside an object
  
  const userX = {
    name: "Priyanshu Kumar",
    age: 20,
    greeting: function () {
      console.log(`My name is ${this.name}`);
      return 10;
    }
  };
  
  // Function call
  const result = userX.greeting(); // "My name is Priyanshu Kumar"
  console.log(result);
  
  // 🌟 Why 'this' instead of object name?
  // 'this' refers to the object that CALLS the function, making it reusable.
  
  const userY = {
    name: "Priyanshu",
    greet: function () {
      console.log(`Hi, I'm ${this.name}`);
    }
  };
  
  const userZ = { name: "Aman" };
  
  // Assign greet method dynamically
  userZ.greet = userY.greet;
  
  userY.greet(); // Hi, I'm Priyanshu ✅
  userZ.greet(); // Hi, I'm Aman ✅ (works correctly because of 'this')
  
  
  // ------------------------------------------------------------
  // 🔹 9️⃣ Nested Objects
  // ------------------------------------------------------------
  const user4 = {
    name: "Priyanshu Kumar",
    age: 20,
    email_id: "priyanshu.speaks17@gmail.com",
    address: {
      city: "Birpur",
      state: "Bihar",
      pin: 854340,
      country: "India"
    }
  };
  
  console.log(user4.address);
  console.log(user4.address.city);
  
  
  // ------------------------------------------------------------
  // 🔹 🔟 OBJECT COPYING — SHALLOW vs DEEP COPY
  // ------------------------------------------------------------
  
  const original = {
    name: "Priyanshu",
    age: 20,
    address: { city: "Birpur", state: "Bihar" }
  };
  
  // =======================================================
  // 🟡 SHALLOW COPY (Spread Operator)
  // =======================================================
  const shallowCopy = { ...original }; // New object (top-level only)
  shallowCopy.name = "Rohit";
  
  console.log(original.name); // "Priyanshu" ✅ (independent)
  shallowCopy.address.city = "Patna";
  console.log(original.address.city); // "Patna" ❌ (shared nested object)
  
  // 🌟 Shallow Copy:
  // Top-level → copied ✅
  // Nested objects → still linked ❌
  
  
  // =======================================================
  // 🟢 DEEP COPY (structuredClone())
  // =======================================================
  const deepCopy = structuredClone(original);
  deepCopy.address.city = "Delhi";
  
  console.log(original.address.city); // "Birpur" ✅
  console.log(deepCopy.address.city); // "Delhi" ✅
  
  
  // ------------------------------------------------------------
  // 🔹 11️⃣ Number Keys in Objects
  // ------------------------------------------------------------
  const objNum = {
    0: "Priyanshu",
    1: 20,
    2: "XYZ"
  };
  
  console.log(objNum[2]);    // "XYZ"
  console.log(objNum["2"]);  // "XYZ"
  
  // 💡 Internally, numeric keys are converted to strings.
  // That’s why arrays are technically special kinds of objects:
  const arr = [11, 22, 33];
  // Internally → { "0": 11, "1": 22, "2": 33 }
  
  
  // ------------------------------------------------------------
  // 🔹 12️⃣ Symbols as Keys
  // ------------------------------------------------------------
  const sym = Symbol("id");
  
  const obj2 = {
    name: "xyz",
    age: 20,
    0: 100,
    [sym]: "Unique Symbol Key"
  };
  
  console.log(obj2[sym]); // "Unique Symbol Key"
  
  // ⭐️ Symbols are unique and never collide with string keys.
  
  
  // ------------------------------------------------------------
  // ⚡ QUICK RECAP
  // ------------------------------------------------------------
  //
  // Object = collection of key–value pairs
  // Keys = strings or symbols
  // Access = dot (.) or bracket [ ]
  // Add/Update = obj.key = val
  // Delete = delete obj.key
  // Copy = {...obj} (shallow) | structuredClone(obj) (deep)
  // Loop = for...in | for...of with Object.keys/entries()
  // Destructure = const {x,y} = obj
  // 'this' → refers to current object calling the method
  // Arrays = object-like structure with numeric string keys
  // ------------------------------------------------------------