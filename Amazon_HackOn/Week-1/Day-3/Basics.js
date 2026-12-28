/**
 * Amazon HackOn Week 1 - Day 3: JavaScript Fundamentals
 * Student: THESANTH V (7376251CS454)
 *
 * Covers:
 * 1. var, let, and const
 * 2. Numbers
 * 3. Strings
 * 4. Boolean
 * 5. Undefined and null
 * 6. typeof
 * 7. Type conversion
 * 8. Arithmetic operators
 * 9. Comparison operators
 * 10. Logical operators
 * 11. Console output
 * 12. User input using Node.js readline
 */

const readline = require("readline");

console.log("=== 1. var, let, and const ===");
var legacyVar = "Function-scoped variable (var)";
let mutableLet = 10;
mutableLet = 20;
const constantPi = 3.14159;
console.log({ legacyVar, mutableLet, constantPi });

console.log("\n=== 2. Numbers ===");
const integerNum = 42;
const floatNum = 8.75;
console.log("Integer:", integerNum, "| Float:", floatNum);

console.log("\n=== 3. Strings ===");
const studentName = "THESANTH V";
const college = "Bannari Amman Institute of Technology";
console.log(`Student: ${studentName} | College: ${college}`);
console.log("Uppercase:", studentName.toUpperCase(), "| Length:", studentName.length);

console.log("\n=== 4. Boolean ===");
const isJavaScriptFun = true;
const hasErrors = false;
console.log("isJavaScriptFun:", isJavaScriptFun, "| hasErrors:", hasErrors);

console.log("\n=== 5. Undefined and null ===");
let notAssigned;
const emptyValue = null;
console.log("notAssigned:", notAssigned, "| emptyValue:", emptyValue);

console.log("\n=== 6. typeof Operator ===");
console.log("typeof integerNum:", typeof integerNum);
console.log("typeof studentName:", typeof studentName);
console.log("typeof isJavaScriptFun:", typeof isJavaScriptFun);
console.log("typeof notAssigned:", typeof notAssigned);
console.log("typeof emptyValue:", typeof emptyValue, "(historic JS quirk)");

console.log("\n=== 7. Type Conversion ===");
const strNum = "100";
const convertedNum = Number(strNum);
const convertedStr = String(250);
const convertedBool = Boolean(1);
console.log("Number('100'):", convertedNum, typeof convertedNum);
console.log("String(250):", convertedStr, typeof convertedStr);
console.log("Boolean(1):", convertedBool, typeof convertedBool);

console.log("\n=== 8. Arithmetic Operators ===");
const a = 15;
const b = 4;
console.log(`a = ${a}, b = ${b}`);
console.log("a + b =", a + b);
console.log("a - b =", a - b);
console.log("a * b =", a * b);
console.log("a / b =", a / b);
console.log("a % b =", a % b);
console.log("a ** b =", a ** b);

console.log("\n=== 9. Comparison Operators ===");
console.log("10 == '10':", 10 == "10");
console.log("10 === '10':", 10 === "10");
console.log("10 !== '10':", 10 !== "10");
console.log("15 > 4:", 15 > 4);
console.log("15 <= 10:", 15 <= 10);

console.log("\n=== 10. Logical Operators ===");
const hasNode = true;
const hasGit = true;
const isOffline = false;
console.log("hasNode && hasGit:", hasNode && hasGit);
console.log("hasNode || isOffline:", hasNode || isOffline);
console.log("!isOffline:", !isOffline);

console.log("\n=== 11 & 12. Console Output & Node.js readline Input ===");
const rl = readline.createInterface({
  input: process.stdin,
  output: process.stdout,
});

rl.question("Enter your favorite language: ", (lang) => {
  const chosen = lang.trim() || "JavaScript";
  console.log(`Great choice! You entered: ${chosen}`);
  rl.close();
});
