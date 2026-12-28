/**
 * 04_SumOfDigits.js
 * Calculates the sum of digits of an integer using a while loop.
 */

function sumOfDigits(num) {
  let n = Math.abs(Math.trunc(num));
  let sum = 0;
  while (n > 0) {
    sum += n % 10;
    n = Math.floor(n / 10);
  }
  return sum;
}

const testNumbers = [12345, 907, 0, -456];
console.log("=== 04. Sum of Digits ===");
for (const n of testNumbers) {
  console.log(`Input: ${n} -> Sum of digits: ${sumOfDigits(n)}`);
}
