//⭐️⭐️⭐️Number Operations
let a = 20;
let b = 364.984572

// 🔥1. Function - ⭐️toFixed() to convert number to its approximation upto input decimal
console.log(b.toFixed(1)); // 365.0 //Approximation of number upto 1 decimal digit
console.log(b.toFixed(2)); // 364.98 // upto 2 decimal digit
console.log(b.toFixed(3)); // 364.985 // and so on....
console.log(b.toFixed(4)); // 364.9846
    // 🌟🌟 Imp. Points :
    // ✨1. toFixed() returns ⭐️string and not number❌
    console.log(typeof b.toFixed(1)); // 👀string
    // ✨2. toFixed() doesn't change the number. As number remains immutable.
    console.log(b); // 364.984572 // b remains unchanged

// 🔥2. Function - ⭐️toPrecision() to precise the number from starting digit
console.log(b.toPrecision(3)); // 365 // approximation upto 0 decimal place 
console.log(b.toPrecision(4)); // 365.0 // upto 1 decimal (bcoz started from 1st digit)
console.log(b.toPrecision(4)); // 365.98 
    // 🌟🌟 Imp. Points :
    // ✨1. returns string
    // ✨2. Doesn't interept the orginal number (of b) value as return new string.

// 🔥3. Function - ⭐️toString() to convert any number into string
console.log(b.toString()); // 364.984572
console.log(typeof b.toString()); // string


// ⭐️⭐️ Math Operations on Number:

// // 🔥1.Function - ⭐️Math.abs() , changes no. to +ve or say without sign.
// console.log(Math.abs(-5)); // 5

// // 🔥2.⭐️Math.PI , to determine value of pie.
// console.log(Math.PI); // 3.141592653589793

// // 🔥3. ⭐️Math.LN10
// console.log(Math.);





