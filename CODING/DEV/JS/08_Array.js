// ARRAY

// ⭐️Declaration of an array:
let arr = [10,21,"Priyanshu",true,3.14];

// ⭐️To print complete array:
console.log(arr);

// M#2: for loop
for(let i=0; i<arr.length; i++){
    arr[i]; // Print each index variable one by one in new line.
}
// M#3: for of loop
// eg-1:
for(let num of arr){
    console.log(num); // etrate one by one in array and printing arr k num
}
// eg-2:
let names = ["Alice", "Bob", "Charlie"];
for (const name of names) {
  console.log(`Hello, ${name}!`);
}


// ⭐️Type of array - ⭐️Object
console.log(typeof arr);

// ⭐️To know the size (length) of arry:
console.log(arr.length);

// ⭐️To access a particular element in array:
console.log(arr[0]);

// ⭐️ Push operation - To insert an element at the end of array:
arr.push(99,100);
arr.push("Perfect");
console.log(arr);

// ⭐️ Pop operation - To delete an element from the end of array:
arr.pop();
console.log(arr);

// ⭐️To insert an element at the start of array:
arr.unshift(0);
arr.unshift(1);
console.log(arr);

// ⭐️To delete an element from the start of array:
arr.shift();
arr.shift();
console.log(arr);

// 🌟⭐️ NOTE: ✨Avoid using unshift() and shift() bcoz it decreases the performance.
// Bcoz: to insert or delete an element from start need to move every elment one place
// forward and to change index of every other elemnt in array which reflect in code.
// ⭐️ push() and pop() can be used safely ,have not any problem like this at all.

// Array is mutable - can make any changes:
arr[0] = 999;
console.log(arr);

// 🌟🌟 NOTE: Const Array: (Mutable but..❓)
// Address will never change as stack will not accept it due to const declaration
// You can modify it by using push() or pop() operation or can update value at any indx
// As bcoz address of array remains the same stored in stack
// eg: completely new array is not possible to declare -:
// const arr = [1,2,3];
// arr = ['x','y','z']; ❌
// ❌No any changes will occured in arr as address of arr in stack reject the new adres

// Copy by Reference concept in Array:
let arr2 = arr; // reference copy hua h - now both array points same memory location.
arr2.push(420); 
arr2[0] = "start";
console.log(arr); // arr2 m change kiya and clearly arr m reflect ho gya


// jitne array h unko tod do and indiviaul elemnts ko bahar niklo and new array m dal do.








