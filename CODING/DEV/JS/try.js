// ================================================================
// 🔹 OBJECT DECLARATION
// ================================================================
const user = {
    name: "Priyanshu",
    age: 20,
    email_id: "priyanshu.speaks17@gmail.com",
    Amount: 326,
    "home address": "Birpur"
  };
  
  
  // ================================================================
  // 🔹 To print:
  // ================================================================
  console.log(user);
  
  // ================================================================
  // 🔹 Typeof:
  // ================================================================
  console.log(typeof user);
  
  
  // ================================================================
  // 🔹 To print individual property of object:
  // ================================================================
  console.log(user.name);
  console.log(user.age);
  
  
  // ================================================================
  // 🌟⭐️NOTE: There are two ways to access value wrt key:
  // ================================================================
  
  // 1. ⭐️Dot notation (When you know the property name directly)
  console.log(user.name); 
  // ✨user.name → "Hey JS, go inside user object and look for the 'name' key and access its value"
  
  // 2. ⭐️Bracket notation (Uses string key)
  // ✨✨Objects in JS store key–value pairs, and those keys are actually strings behind the scenes.
  // And those key strings are stored in variable called keys.
  // Here, the part inside [ ] is treated as a string, not code.
  // So JS looks for a property named “name” inside the object.
  // ✨user["name"]→ “Hey JS, go inside the user object and fetch the property whose key is 'name'.”
  console.log(user["name"]);
  
  // 🌟UseCase: When we want to store key with space in bw this can only possible through string key:
  // eg: "home address" = "Birpur" 
  console.log(user["home address"]);
  
  
  // ================================================================
  // 💡 Example of why we need [ ]:
  // ================================================================
  let key = "email_id";
  
  console.log(user[key]);      // ✅ Works → looks for "email_id"
  console.log(user["email_id"]); // ✅ Works
  console.log(user.email_id);   // Also works
  console.log(user.key);       // ❌ Wrong (undefined) → looks for a literal property named "key"
  
  
  // ================================================================
  // 🔹 To create new property or update value of existing property:
  // ================================================================
  user.addhar = 1234; // addhar not available lets create it
  user.Amount = 32000; // its avaialable lets update it
  console.log(user);
  
  
  // ================================================================
  // 🔹 To delete a propert :
  // ================================================================
  delete user.email_id;
  console.log(user);
  
  
  // ================================================================
  // 🔥🔥Concept of Point of Reference in Objects:
  // ================================================================
  // ✨In JS, objects are stored by reference, not by value. So when you assign one object to another
  //  variable, both variables point to the same memory location — ⭐️changing one affects the other.
  
  const user2 = user; // // user2 references the same object
  user2.name = "Alex";
  console.log(user.name); // "Alex" (both point to same object)
  
  
  // ================================================================
  // 🔥🔥Operations performed on Objects:
  // ================================================================
  
  // 1. Object.keys(obj)
  // 🌟It returns an array of the object’s own keys in string format.
  console.log(Object.keys(user2));
  
  // 2. Object.values(obj)
  console.log(Object.values(user2));
  
  // 3. Object.entries(obj) // ⭐️⭐️Very Imp.
  // 🌟It returns an array of key–value pairs, where each pair is itself an array 
  // in the form [key, value].
  console.log(Object.entries(user2));
  
  
  // ================================================================
  // 4. 🔥Object Destructuring
  // ================================================================
  // A short and clean way to extract values from an object and assign them to variables.
  // ⭐️Object Destructuring extracts values from objects into separate variables using {} syntax.
  // ✨You can rename keys while extracting using 👀key: newName.
  const user3 = { name: "Priyanshu", age: 20, city: "Delhi" };
  
  // Basic destructuring
  const { name, age } = user3;
  console.log(name); // Priyanshu
  console.log(age);  // 20
  
  // Destructuring with ⭐️renaming
  const { city: hometown } = user3; // accessed value through city key than assigned it to hometown.
  console.log(hometown); // Delhi
  
  
  // ================================================================
  // 5. 🔥loop operation on object
  // ================================================================
  // ⭐️⭐️for in loop (👀 Not recommended method)
  for(let key in user){
     console.log(key, user[key]); // key value
     // console.log(key, user.key) ❌ incorrect as user.key search for key in object (doesn't exist)
  }
  
  // ⭐️⭐️for of loop (⭐️Always Recommended)
  // apllicable on array or string - so 1st convert object into array using ✨Object.keys(obj)
  for(let keys of Object.keys(user)){
     console.log(keys);
  }
  // ⭐️Very Imp.
  // To print both key,value pair
  for(let values of Object.entries(user)){
     console.log(values);
  }
  // still need destructuring, so applying array destructuring :
  for(let [keys,values] of Object.entries(user)){
     console.log(keys,values);
  }
  // explanation: 
  // ....
  
  
  
  // ================================================================
  // 🔥🔥Methods in JS
  // ================================================================
  // 🔹 Function
  // A function is a standalone block of code that can be called independently. It’s not tied to any 
  // object. You can store it in variables, pass it as arguments, or return it from other functions.
  // 🔹 Method
  // A method is just a function that belongs to an object (it’s a property whose value is a function).
  // ➡️ The key difference is that methods are functions stored inside objects.
  
  const userX = {
     name: "Priyanshu Kumar",
     age: 20,
     greeting: function(){
        console.log(`My name is ${this.name}`);
        return 10;
     }
  }
  // ✨Function calling
  const store = userX.greeting(); // userX object is going to greeting key and calling the function.
  console.log(store);
  
  
  // ================================================================
  // 🌟⭐️NOTE: why using this insted of object name itself ??
  // ================================================================
  // ⭐️We use this.name because this refers to the current object that is calling the function.
  // this start pointing the same object in which it is created
  const userY = {
     name: "Priyanshu",
     greet: function() {
       console.log(`Hi, I'm ${userY.name}`); // ❌Used userY insted of this
     }
   };
   
   const userZ = {
     name: "Aman"
   };
  
  // 🟢 Adding (updating) greet function later
  userZ.greet = userY.greet;
  userY.greet(); // Hi, I’m Priyanshu ✅
  userZ.greet(); // Hi, I’m Priyanshu ❌❌ // It should be Hi, I’m Aman
  
  
  // ================================================================
  // 🔥🔥Nested Object:
  // ================================================================
  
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
  }
  // To access:
  console.log(user4.address);
  console.log(user4.address.city);
  
  
  // ================================================================
  // 🚀 OBJECT COPYING IN JAVASCRIPT — SHALLOW COPY vs DEEP COPY
  // ================================================================
  
  // Original object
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
  
  // =======================================================
  // 🔥 SHALLOW COPY — using Spread Operator (...)
  // =======================================================
  
  const user5 = { ...user4 };  // user4 and user5 are stored at different memory locations (top-level)
  user5.name = "Rohit Negi";
  
  console.log(user4.name); // "Priyanshu Kumar" ✅ (no change in user4)
  
  // 🌟⭐️ NOTE:
  // Spread operator creates a SHALLOW COPY, not a DEEP COPY.
  //
  // Meaning:
  // • Top-level properties (like name, age, email_id) are copied independently.
  // • Nested objects (like address) are still referenced — shared between copies.
  
  user5.address.city = "Patna";
  console.log(user4.address.city); // "Patna" ❌ (changed in both)
  
  // 🧠 Summary:
  // Spread operator = SHALLOW COPY
  // → Top-level data → copied separately ✅
  // → Nested objects → linked by reference ❌
  
  // =======================================================
  // 💎 DEEP COPY — using structuredClone()
  // =======================================================
  
  // ✅ structuredClone() creates a completely independent DEEP COPY
  const user6 = structuredClone(user4);
  
  user6.address.city = "Delhi";
  console.log(user4.address.city); // "Birpur" ✅ (unchanged)
  console.log(user6.address.city); // "Delhi" ✅ (changed only in user6)
  
  
  // ================================================================
  // 🌟⭐️NOTE: Numbers can also be used as key
  // ================================================================
  // Behind the scene these numbers are also stored in the form of string
  const obj = { 
     0: "Priyanshu",
     1: 20,
     2: "XYZ"
  }
  // To access it:
  console.log(user[2]);
  // or
  console.log(user["2"]);
  
  
  // ================================================================
  // ⭐️Array is also created internally in the same way (index 0,1,2.. are stored as keys in string 
  // format ) thats why Array are Objects in Javascript
  // ================================================================
  
  const arr = [11,22,33];
  // const arr = {
  //       0: 11,
  //       1: 22,
  //       2: 33,
  // }
  
  
  // ================================================================
  // NOTE: key can be : String or Symbol
  // To use symbol as key you have to place key name in [] bracket
  // ================================================================
  const sym = Symbol("id");
  
  const obj2 = {
        name : "xyz",
        age: 20,
        0: 100,
        [sym]: "I am using symbol as key"
  }
  // To access :
  console.log(obj2[sym]);
  
  