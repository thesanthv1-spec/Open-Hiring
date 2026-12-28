/**
 * 05_ReverseNumber.js
 * Reverses the digits of an integer using a while loop.
 */

function reverseNumber(num) {
  const sign = num < 0 ? -1 : 1;
  let n = Math.abs(Math.trunc(num));
  let reversed = 0;
  while (n > 0) {
    reversed = reversed * 10 + (n % 10);
    n = Math.floor(n / 10);
  }
  return sign * reversed;
}

const testNumbers = [1234, 500, 7, 0, -892];
console.log("=== 05. Reverse Number ===");
for (const n of testNumbers) {
  console.log(`Input: ${n} -> Reversed: ${reverseNumber(n)}`);
}
