# 190. Reverse Bits

**Platform:** LeetCode  
**Problem Number:** 190  
**Category:** Bit Manipulation  
**Difficulty:** Easy  
**Language:** Java  
**Problem:** [Reverse Bits](https://leetcode.com/problems/reverse-bits/)

## Problem Overview

Given a 32-bit integer, reverse the order of its 32 binary bits and return the resulting integer.

The operation reverses the binary representation, not the decimal digits.

## Example 1

**Input:**

```text
n = 43261596
```

**Binary representation:**

```text
00000010100101000001111010011100
```

**Reversed binary:**

```text
00111001011110000010100101000000
```

**Output:**

```text
964176192
```

## Example 2

**Input:**

```text
n = 2147483644
```

**Output:**

```text
1073741822
```

## Solution Approach

The problem can be solved efficiently using bitwise operators.

1. Initialize a variable `result` to 0.
2. Iterate exactly 32 times because an integer contains 32 bits.
3. Extract the rightmost bit of `n` using `n & 1`.
4. Shift `result` one position to the left using `result << 1`.
5. Append the extracted bit using bitwise OR (`|`).
6. Shift `n` one position to the right using the unsigned right-shift operator (`>>>`).
7. Return the final result.

## Java Solution

```java
class Solution {
    public int reverseBits(int n) {

        int result = 0;

        for (int i = 0; i < 32; i++) {

            result = (result << 1) | (n & 1);

            n >>>= 1;
        }

        return result;
    }
}
```

## Code Explanation

### 1. Initialize the Result

```java
int result = 0;
```

Creates a variable to store the reversed binary representation.

### 2. Iterate Through 32 Bits

```java
for (int i = 0; i < 32; i++)
```

Executes the loop exactly 32 times to process every bit.

### 3. Extract the Rightmost Bit

```java
n & 1
```

Uses bitwise AND to extract the last bit of the input integer.

### 4. Shift and Append the Bit

```java
result = (result << 1) | (n & 1);
```

Shifts the result left by one position and inserts the extracted bit into its rightmost position.

### 5. Shift the Input Right

```java
n >>>= 1;
```

Uses unsigned right shift to discard the processed bit and move the next bit into the rightmost position.

### 6. Return the Result

```java
return result;
```

Returns the integer containing the reversed 32-bit representation.

## Important Bitwise Operators

| Operator | Name | Purpose |
|---|---|---|
| `<<` | Left shift | Moves bits left |
| `>>>` | Unsigned right shift | Moves bits right and fills with zeros |
| `&` | Bitwise AND | Extracts the rightmost bit |
| `|` | Bitwise OR | Combines the extracted bit with the result |

## Complexity Analysis

**Time Complexity: O(1)**

The algorithm processes exactly 32 bits, regardless of the input value.

**Auxiliary Space Complexity: O(1)**

Only a fixed number of integer variables are used.

## Optimization for Multiple Calls

A precomputed lookup table can improve performance when the function is called many times.

The integer can be divided into four 8-bit bytes. A lookup table stores the reversed value for every possible byte (0–255).

Each input can then be processed using four table lookups and bitwise operations instead of reversing all 32 bits individually.

## Key Concepts Learned

- Binary number representation
- 32-bit signed integers
- Bit manipulation
- Bitwise AND (`&`)
- Bitwise OR (`|`)
- Left shift (`<<`)
- Unsigned right shift (`>>>`)
- Bit extraction
- Bit reversal
- Lookup table optimization
- Time and space complexity

## Key Takeaway

Bit manipulation allows us to work directly with the binary representation of integers. By extracting one bit at a time, shifting the result, and appending the extracted bit, we can reverse a 32-bit integer efficiently using constant time and constant auxiliary space.
