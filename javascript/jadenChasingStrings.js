let fruits = ["Banana", "Orange", "Apple", "Mango"];
fruits.push("Kiwi");
let numCallbacks = 0;
fruits.forEach(fruit => {
    console.log(fruit);
    numCallbacks++;
});
console.log(numCallbacks);
