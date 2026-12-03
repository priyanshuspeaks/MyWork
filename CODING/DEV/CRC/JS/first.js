console.log("Working in external JS File!");

// 👉variable declaration

// var
var a = 10;
console.log(a);
// ✨Var can stor anything (eg: functions)
// ✨Redeclaration and reinitialisation allowed in JS for var only
var a = "Amit"; // redeclare
console.log(a);
a = 23.5; // reinitialise
console.log(a);

// let
// ✨Redeclaration not allowed for let.
// let can store 
let b = 44;
console.log(b);
b = "Hey";
console.log(b);

// const
const c = 30;
// ✨Neither Redeclaration nor reinitialisation allowed for const

// Another method without mentioning any type (Not recomended):
// eg:
d = 11;
console.log(d);













// Compiled vs Runtime error 
// Compiler compile whole code at once while Interepeter do it line by line.