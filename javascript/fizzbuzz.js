/** Naive solution */
function fizzBuzz() { /** Most Dry */
    'use strict';
    // print all numbers from 1 to 100. for multiples of 3, instead of number print Fizz, for multiples of 5 print buzz, for multiples of 3 & 5 print fizzbuzz
    let print = console.log.bind(console);
    for (var i = 1; i <= 100; i++) {
        /** output keeps track avoid reduntant repetition */
        var output = '';
        /** variables for modulo check operations, not expensive in terms of performance */
        let currentNumDivisibleBy3 = (i % 3 === 0);
        let currentNumDivisibleBy5 = (i % 5 === 0);
        if (currentNumDivisibleBy3) {
            output += "Fizz";
        }
        if (currentNumDivisibleBy5) {
            output += "Buzz";
        }
         if (!currentNumDivisibleBy3 && !currentNumDivisibleBy5) {
            output += i;
        } 
        print(output);
    }
};

// fizzBuzz();

function fizBuzzParameters(len, fizzNum, buzzNum) {
    /** implement default values for a backwards compatible solution - public API immense user base */
    len = len || 100;
    fizzNum = fizzNum || 3;
    buzzNum = buzzNum || 5;

    let print = console.log.bind(console);
    for (var i = 1; i <= len; i++) {
        let output = '';
        if (i % fizzNum === 0) {
            output += 'Fizz';
        }
        if (i % buzzNum === 0) {
            output += 'Buzz';
        }
        if (i % fizzNum !== 0 && i % buzzNum !== 0) {
            output += i;
        }
        print(output);
    }
}

fizBuzzParameters();

