
# Reverse Integer

**Platform:** LeetCode  
**Problem Number:** 7  
**Category:** Math  
**Language:** Java  
**Difficulty:** Medium  
**Problem:** [Reverse Integer](https://leetcode.com/problems/reverse-integer/)

## Problem Overview

Given a signed 32-bit integer `x`, reverse its digits and return the reversed integer.

If reversing the integer causes the result to exceed the signed 32-bit integer range, return `0`.

The allowed range is:

- Minimum: -2,147,483,648
- Maximum: 2,147,483,647

The solution must handle positive numbers, negative numbers, and numbers ending in zero.

The problem also requires handling integer overflow without using 64-bit integers.

## Examples

### Example 1

**Input:**

```text
x = 123
```

**Output:**

```text
321
```

### Example 2

**Input:**

```text
x = -123
```

**Output:**

```text
-321
```

### Example 3

**Input:**

```text
x = 120
```

**Output:**

```text
21
```

### Example 4: Integer Overflow

**Input:**

```text
x = 1534236469
```

**Output:**

```text
0
```

The reversed value exceeds the maximum signed 32-bit integer range.

## Solution Approach

The problem can be solved using arithmetic operations and a `while` loop.

1. Initialize `reversed` to `0`.
2. Extract the last digit of `x` using the modulo operator (`%`).
3. Remove the last digit using integer division (`/`).
4. Check whether appending the extracted digit would cause integer overflow.
5. If the value exceeds the signed 32-bit integer range, return `0`.
6. Otherwise, update the reversed number using `reversed * 10 + digit`.
7. Repeat until the original number becomes `0`.
8. Return the reversed integer.

The algorithm uses only 32-bit integer variables.

## Java Solution

```java
class Solution {
    public int reverse(int x) {

        int reversed = 0;

        while (x != 0) {

            int digit = x % 10;
            x = x / 10;

            if (reversed > Integer.MAX_VALUE / 10 ||
                (reversed == Integer.MAX_VALUE / 10 && digit > 7)) {
                return 0;
            }

            if (reversed < Integer.MIN_VALUE / 10 ||
                (reversed == Integer.MIN_VALUE / 10 && digit < -8)) {
                return 0;
            }

            reversed = reversed * 10 + digit;
        }

        return reversed;
    }
}
```

## Understanding the Important Concepts

### 1. Modulo Operator (%)

The modulo operator returns the remainder after division.

```java
int digit = x % 10;
```

Dividing a number by 10 and taking its remainder gives its last digit.

For example:

```java
123 % 10 = 3
```

Therefore, `digit` stores `3`.

For negative numbers:

```java
-123 % 10 = -3
```

Java preserves the sign of the dividend in the remainder.

### 2. Integer Division (/)

Integer division removes the last digit when dividing a whole number by 10.

```java
x = x / 10;
```

For example:

```java
123 / 10 = 12
12 / 10 = 1
1 / 10 = 0
```

Java truncates integer division toward zero.

This also works for negative numbers:

```java
-123 / 10 = -12
```

### 3. Building the Reversed Number

```java
reversed = reversed * 10 + digit;
```

This statement appends the extracted digit to the current reversed number.

For example:

```java
reversed = 3;
digit = 2;
```

Calculation:

```java
reversed = 3 * 10 + 2;
```

Result:

```java
reversed = 32;
```

The same process continues until all digits are extracted.

### 4. Understanding the While Loop

```java
while (x != 0)
```

The loop executes as long as the original number has digits remaining.

Each iteration:

- Extracts the last digit.
- Removes the last digit from `x`.
- Checks for overflow.
- Adds the digit to the reversed number.

The loop stops when `x` becomes `0`.

### 5. Understanding Integer.MAX_VALUE

Java provides the constant:

```java
Integer.MAX_VALUE
```

It represents the maximum signed 32-bit integer:

```text
2147483647
```

Before appending a new digit, we check:

```java
if (reversed > Integer.MAX_VALUE / 10 ||
    (reversed == Integer.MAX_VALUE / 10 && digit > 7)) {
    return 0;
}
```

The maximum value divided by 10 is:

```text
214748364
```

If the reversed value is already greater than this, multiplying it by 10 will cause overflow.

If it is exactly equal to this value, the appended digit must not exceed `7`.

### 6. Understanding Integer.MIN_VALUE

Java also provides:

```java
Integer.MIN_VALUE
```

It represents the minimum signed 32-bit integer:

```text
-2147483648
```

Before appending a negative digit, we check:

```java
if (reversed < Integer.MIN_VALUE / 10 ||
    (reversed == Integer.MIN_VALUE / 10 && digit < -8)) {
    return 0;
}
```

The minimum value divided by 10 is:

```text
-214748364
```

If the reversed value is already smaller than this, multiplying it by 10 will cause overflow.

If it equals this value, the appended digit must not be smaller than `-8`.

### 7. Handling Negative Numbers

Java's modulo and division operators preserve the sign for negative integers.

For example:

```java
-123 % 10 = -3
-123 / 10 = -12
```

Because the extracted digits are negative, the reversed result remains negative automatically.

No separate sign-handling logic is necessary.

### 8. Handling Integer Overflow

The problem does not allow storing 64-bit integers.

Therefore, we must check the value before performing:

```java
reversed = reversed * 10 + digit;
```

The overflow checks ensure that the multiplication and addition remain within the signed 32-bit integer range.

If the result would exceed the range, the method returns `0`.

## Dry Run

### Input

```text
x = 123
```

Initial values:

```java
reversed = 0
x = 123
```

| Iteration | x | Extracted digit | Calculation | Reversed |
|---|---:|---:|---|---:|
| 1 | 123 | 3 | 0 * 10 + 3 | 3 |
| 2 | 12 | 2 | 3 * 10 + 2 | 32 |
| 3 | 1 | 1 | 32 * 10 + 1 | 321 |

After the third iteration, `x` becomes `0`.

The loop terminates and returns `321`.

### Final Output

```text
321
```

## Complexity Analysis

**Time Complexity: O(log10 |x|)**

Every iteration removes one digit from the original integer.

The number of iterations is proportional to the number of digits in `x`.

Therefore, the time complexity is O(log10 |x|).

**Space Complexity: O(1)**

The solution uses a fixed number of integer variables.

No additional arrays, strings, collections, or other data structures are required.

## Concepts Learned

- Reversing an integer mathematically
- While loops
- Modulo operator (`%`)
- Integer division (`/`)
- Compound arithmetic operations
- Positive and negative number handling
- Signed 32-bit integer range
- Integer overflow detection
- `Integer.MAX_VALUE`
- `Integer.MIN_VALUE`
- Time and space complexity

## Key Takeaway

An integer can be reversed efficiently by extracting its digits from right to left and building a new number from left to right.

The most important part of this problem is checking for integer overflow before multiplying and adding the next digit.

This approach handles positive numbers, negative numbers, trailing zeros, and overflow without using 64-bit integers or additional data structures.
```
