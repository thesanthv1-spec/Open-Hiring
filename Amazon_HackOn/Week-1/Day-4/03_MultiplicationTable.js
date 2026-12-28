/**
 * 03_MultiplicationTable.js
 * Prints the multiplication table for a given number up to a limit using a for loop.
 */

function printTable(num, limit = 10) {
  console.log(`--- Multiplication Table of ${num} ---`);
  for (let i = 1; i <= limit; i++) {
    console.log(`${num} x ${i} = ${num * i}`);
  }
}

console.log("=== 03. Multiplication Table ===");
printTable(7, 10);
printTable(0, 5);
