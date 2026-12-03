// How to make variables:
    // ⭐️M#1: let
let fname = 'Priyanshu'; // or "Priyanshu" both works
let lname = "Kumar";
let age = 20;

lname = "Kumar Sah" // can update "let" variable
console.log(fname, lname);
console.log("My age is ", age);

    // ⭐️M#2: const
const pie = 3.14;
const born_year = 2005;
// 🌟NOTE: Value must be assigned at the time of declaration of const (constant)

// pie = 4.14; ❌ Const cant be changed (updated) once declared
console.log(pie);

    //⭐️M#3: var (old method, we dont use it now)
var a = 15;
var a = 16; // This is called global scope.
var a = 17; // ✨In var we can declare same variable multiple times

console.log(a);

if(true){
    a = 18; // ✨var donot respect loop or conditionals scope.
    // i.e. Assignments inside if or loops will affect the global variable.
    // ✨But var respects global as well as functional scope.
}

console.log(a);

function fun(){
    a = 19;
}
fun();

console.log(a);


