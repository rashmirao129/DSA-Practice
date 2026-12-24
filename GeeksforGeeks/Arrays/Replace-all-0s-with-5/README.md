
# Replace all 0's with 5

**Platform:** GeeksforGeeks  
**Track:** Problem Solving  
**Category:** Basic Programming / Number Manipulation  
**Difficulty:** Basic  
**Language:** Java  
**Problem Link:** [Replace all 0's with 5](https://www.geeksforgeeks.org/problems/replace-all-0s-with-5/1)

---

## Problem Overview

Given an integer `n`, convert all occurrences of the digit `0` into `5`.

Return the modified integer.

If the number contains no zeroes, return the original number.

## Examples

### Example 1

**Input:**

```text
n = 1004
```

**Output:**

```text
1554
```

**Explanation:**

The number 1004 contains two zeroes. Replacing both zeroes with five produces 1554.

### Example 2

**Input:**

```text
n = 121
```

**Output:**

```text
121
```

**Explanation:**

Since the number contains no zeroes, it remains unchanged.

### Example 3

**Input:**

```text
n = 0
```

**Output:**

```text
5
```

**Explanation:**

The number itself is zero, so it is replaced with five.

---

## Solution Approach

The problem is solved using digit extraction and place-value manipulation.

1. Handle the special case where the input number is zero.
2. Initialize `result` to zero.
3. Initialize `place` to one.
4. Extract the last digit using the modulo operator `% 10`.
5. If the extracted digit is zero, replace it with five.
6. Multiply the digit by its corresponding place value.
7. Add the calculated value to the result.
8. Multiply the place value by ten.
9. Remove the last digit using integer division by ten.
10. Repeat until all digits have been processed.
11. Return the converted number.

The place-value multiplier ensures that the original digit positions are preserved.

---

## Java Solution

```java
class Solution {
    public int convertFive(int n) {

        if (n == 0) {
            return 5;
        }

        int result = 0;
        int place = 1;

        while (n > 0) {

            int digit = n % 10;

            if (digit == 0) {
                digit = 5;
            }

            result = result + (digit * place);

            place = place * 10;

            n = n / 10;
        }

        return result;
    }
}
```

---

## Code Explanation

### 1. Handle Zero Input

```java
if (n == 0) {
    return 5;
}
```

Handles the special case where the entire input number is zero.

### 2. Initialize Variables

```java
int result = 0;
int place = 1;
```

- `result` stores the converted number.
- `place` tracks the position of each digit.

### 3. Extract the Last Digit

```java
int digit = n % 10;
```

The modulo operator extracts the last digit of the number.

For example, `1004 % 10` returns `4`.

### 4. Replace Zero with Five

```java
if (digit == 0) {
    digit = 5;
}
```

Replaces the extracted digit with five whenever it is zero.

### 5. Add the Digit at Its Correct Position

```java
result = result + (digit * place);
```

Multiplies the digit by its place value and adds it to the result.

### 6. Update the Place Value

```java
place = place * 10;
```

Moves to the next decimal position: ones, tens, hundreds, and thousands.

### 7. Remove the Last Digit

```java
n = n / 10;
```

Removes the last digit using integer division.

### 8. Return the Result

```java
return result;
```

Returns the converted number after processing every digit.

---

## Dry Run

**Input:**

```text
n = 1004
```

Initial values:

```text
result = 0
place = 1
```

| Iteration | n | Extracted Digit | Replaced Digit | Place | Result |
|---|---:|---:|---:|---:|---:|
| 1 | 1004 | 4 | 4 | 1 | 4 |
| 2 | 100 | 0 | 5 | 10 | 54 |
| 3 | 10 | 0 | 5 | 100 | 554 |
| 4 | 1 | 1 | 1 | 1000 | 1554 |

**Final Output:**

```text
1554
```

---

## Complexity Analysis

Let `d` represent the number of digits in the input number.

- **Time Complexity:** O(log n), because the number is divided by ten in every iteration.
- **Auxiliary Space:** O(1), because only a fixed number of variables are used.

---

## Concepts Learned

- Integer arithmetic
- Modulo operator `%`
- Integer division `/`
- Digit extraction
- Digit replacement
- Place-value manipulation
- Multiplication
- `while` loop
- Conditional statements
- Edge-case handling
- Time and space complexity

---

## Key Takeaways

- Use `% 10` to extract the last digit.
- Use `/ 10` to remove the last digit.
- Replace every zero with five.
- Use a place-value multiplier to preserve digit positions.
- Handle zero as a special case.
- The solution achieves O(log n) time complexity and O(1) auxiliary space.
