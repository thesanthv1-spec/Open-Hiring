/**
 * 02_LeapYear.js
 * Checks whether a given year is a Leap Year.
 */

function isLeapYear(year) {
  if (year <= 0) {
    return "Invalid year (must be > 0)";
  }
  if ((year % 4 === 0 && year % 100 !== 0) || year % 400 === 0) {
    return `${year} is a Leap Year`;
  } else {
    return `${year} is NOT a Leap Year`;
  }
}

const testYears = [2024, 2023, 2000, 1900, 2026, -4];
console.log("=== 02. Leap Year Checker ===");
for (const y of testYears) {
  console.log(`Input: ${y} -> ${isLeapYear(y)}`);
}
