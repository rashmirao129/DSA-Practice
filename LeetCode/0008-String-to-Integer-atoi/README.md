
# String to Integer (atoi)

**Platform:** LeetCode  
**Problem Number:** 8  
**Difficulty:** Medium  
**Language:** Java  
**Problem:** [String to Integer (atoi)](https://leetcode.com/problems/string-to-integer-atoi/)

## Problem Overview

The objective is to implement a function that converts a string into a 32-bit signed integer.

The conversion follows these rules:

1. Ignore leading whitespace.
2. Determine the sign using `+` or `-`. Assume positive if no sign is present.
3. Read consecutive digits until a non-digit character or the end of the string is reached.
4. Return 0 if no digits are read.
5. Clamp the result to the 32-bit signed integer range if it exceeds the limits.

## Solution Approach

1. Calculate the string length and initialize the index to 0.
2. Skip leading spaces.
3. Determine the sign of the number.
4. Set the appropriate integer limit based on the sign.
5. Traverse the string and process consecutive digit characters.
6. Convert each digit manually using `ch - '0'`.
7. Check for overflow before appending each digit.
8. Clamp the result to `Integer.MAX_VALUE` or `Integer.MIN_VALUE` if necessary.
9. Apply the sign and return the result.

## Java Solution

```java
class Solution {
    public int myAtoi(String s) {

        int n = s.length();
        int i = 0;

        while (i < n && s.charAt(i) == ' ') {
            i++;
        }

        int sign = 1;

        if (i < n && (s.charAt(i) == '+' || s.charAt(i) == '-')) {

            if (s.charAt(i) == '-') {
                sign = -1;
            }

            i++;
        }

        long limit = (sign == 1) ? 2147483647L : 2147483648L;

        long value = 0;

        while (i < n) {

            char ch = s.charAt(i);

            if (ch < '0' || ch > '9') {
                break;
            }

            int digit = ch - '0';

            if (value > (limit - digit) / 10) {
                return (sign == 1) ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            }

            value = value * 10 + digit;

            i++;
        }

        return (int) (sign * value);
    }
}
```

## Examples

| Input | Output |
|---|---:|
| `"42"` | 42 |
| `" -042"` | -42 |
| `"1337c0d3"` | 1337 |
| `"0-1"` | 0 |
| `"words and 987"` | 0 |
| `"2147483648"` | 2147483647 |
| `"-2147483649"` | -2147483648 |

## Complexity Analysis

- **Time Complexity:** O(n) - Each character is processed at most once.
- **Auxiliary Space:** O(1) - Only a fixed number of variables are used.

## Concepts Learned

- String traversal
- `length()`
- `charAt()`
- Character comparison
- Character-to-integer conversion
- `while` loops
- Conditional statements
- Ternary operator
- Sign handling
- Integer overflow
- 32-bit signed integer limits
- Manual numeric conversion
