 // 🔥🔥🔥OBJECT
 // ✨An object is a collection of key–value pairs. Each pair is called a property.

 // Declaration:
 const user = {
    name: "Priyanshu",
    age: 20,
    email_id: "priyanshu.speaks17@gmail.com",
    Amount: 326,
    "home address": "Birpur"
 }
 
 // To print:
 console.log(user);
 // Typeof:
 console.log(typeof user);

 // To print individual property of object:
 console.log(user.name);
 console.log(user.age);

 // 🌟⭐️NOTE: There are two ways to access value wrt key:

 // 1. ⭐️Dot notation (When you know the property name directly)
 console.log(user.name); 
 // ✨user.name → "Hey JS, go inside user object and look for the "name" key and access its value"

 // 2. ⭐️Bracket notation (Uses string key)
 // ✨✨Objects in JS store key–value pairs, and those keys are actually strings behind the scenes.
 // And those key strings are stored in variable called keys.
 // Here, the part inside [ ] is treated as a string, not code.
 // So JS looks for a property named “name” inside the object.
 // ✨user["name"]→ “Hey JS, go inside the user object and fetch the property whose key is "name".”
 console.log(user["name"]);

 // 🌟UseCase: When we want to store key with space in bw this can only possible through string key:
 // eg: "home address" = "Birpur" 
 console.log(user["home address"]);


 // 💡 Example of why we need [ ]:
 let key = "email_id";

console.log(user[key]);      // ✅ Works → looks for "email_id"
console.log(user["email_id"]); // ✅ Works
console.log(user.email_id);   // Also works
console.log(user.key);       // ❌ Wrong (undefined) → looks for a literal property named "key"


 // To create new property or update value of existing property:

 user.addhar = 1234; // addhar not available lets create it
 user.Amount = 32000; // its avaialable lets update it
 console.log(user);

 // To delete a propert :
 delete user.email_id;
 console.log(user);

 // 🔥🔥Concept of Point of Reference in Objects:
 // ✨In JS, objects are stored by reference, not by value. So when you assign one object to another
//  variable, both variables point to the same memory location — ⭐️changing one affects the other.

const user2 = user; // // user2 references the same object
user2.name = "Alex";
console.log(user.name); // "Alex" (both point to same object)

// 🔥🔥Operations performed on Objects:

// 1. Object.keys(obj)
// 🌟It returns an array of the object’s own keys in string format.
console.log(Object.keys(user2));

// 2. Object.values(obj)
console.log(Object.values(user2));

// 3. Object.entries(obj) // ⭐️⭐️Very Imp.
// 🌟It returns an array of key–value pairs, where each pair is itself an array 
// in the form [key, value].
console.log(Object.entries(user2));


// 4. 🔥Object Destructuring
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


// 5. 🔥loop operation on object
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


// 🔥🔥Methods in JS
// 🔹 Function
// A function is a standalone block of code that can be called independently. It’s not tied to any 
// object. You can store it in variables, pass it as arguments, or return it from other functions.
// 🔹 Method
// A method is just a function that belongs to an object (it’s a property whose value is a function).
// ➡️ The key difference is that methods are functions stored inside objects.

const detail = {
   name: "Priyanshu Kumar",
   age: 20,
   greeting: function(){
      console.log(`My name is ${this.name}`);
      return 10;
   }
}
// Function calling
const store = user.greeting;
console.log(store);






