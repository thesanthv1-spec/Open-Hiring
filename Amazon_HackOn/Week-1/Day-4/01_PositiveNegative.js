/**
 * 01_PositiveNegative.js
 * Checks whether a number is Positive, Negative, or Zero using if / else if / else.
 */

function classifyNumber(num) {
  if (num > 0) {
    return `${num} is Positive`;
  } else if (num < 0) {
    return `${num} is Negative`;
  } else {
    return `${num} is Zero`;
  }
}

const testCases = [25, -14, 0, 3.14, -0.5];
console.log("=== 01. Positive, Negative, or Zero ===");
for (const n of testCases) {
  console.log(`Input: ${n} -> ${classifyNumber(n)}`);
}
