// Datatypes are of 2 types:

// Primitive : fundamental datatypes
    // number, string, boolean, undefined, null, bigint, symbol
// Non-primitive : Made using Primitive datatypes.
    // array, object, function

// ⭐️⭐️Primitive Datatypes:

// ⭐️number
let a = 12;
let b = 2.22;
console.log(a,b);

// ⭐️string
let name = "My name is Priyanshu.";
let address = "I am from Bihar."
console.log(name, address);

// ⭐️boolean (true or false)
let login = true;
let f = false;
console.log(login, f);

// ⭐️undefined;
let user; // since no value is assigned so will print undefined.
console.log(user);

// ⭐️bigint
let num = 423870285082358n; // putting n at end reprents bigint in size
console.log(num);

// ⭐️null
// ✨When we intentinally want to put nothing in the variable than use null.
// ✨Purpose: Represents the intentional absence of any object value. 
//            It is a primitive value that is explicitly assigned by a 
//            developer to indicate "no value."
// ❓null vs. undefined: 
// undefined is the default while nothing is assigned. 
// null is an explicit assignment of "nothing."

let data = null; // Intentionally set to have no value

// 🌟UseCase of null in Real world code:
// Example: I search for temp. of Birpur, Possible answer from server are:
// case-1: Database know Birpur and find out temp. so will return some data.
// case-2: Dtabase have Birpur but unable to find the temp. at that moment due
//         to some problem so will return - null in this case and therefore we
//         will show message "sorry not able to find temp at now, try after sometime"
// case-3: Birpur doesn't exists in the database so will return - undefined and will
//         display "Enter a valid city name"

//eg:
// let weather = current_weather("Birpur");
// possibilities
// 25
// null
// undefined

// ⭐️symbol
// use when we want to create a unique value of an id 
const id1 = Symbol("id");
console.log(id1);

const id2 = Symbol("id"); // unique value wrt id is created and stored in id2 const.
console.log(id2);

console.log(id1==id2); // since Symbol always creates unique value so outpur is false


// ⭐️⭐️ Non-Primitive Datatypes:

// ⭐️array
let arr = [10,20,11,"Priyanshu",true];

// ⭐️object
// ✨present in (key, value) pair

//eg: Priyanshhu 20 243 gen
let student = {
    name: "Priyanshu", // key, value pair
    age: 20, 
    roll_no : 243,
    category: "OBC"
}

// ⭐️function
function fun(){
    console.log("Hello");
}
fun();

//🌟👀 NOTE: A function can be stored in the variable
//eg:
let store = function(){
    console.log("Ye kya h?");
}
console.log(store);
// To call it by using variable:
store();

