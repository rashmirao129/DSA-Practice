
# Integer to Roman

**Platform:** LeetCode  
**Track:** Data Structures and Algorithms  
**Category:** Strings / Greedy  
**Difficulty:** Medium  
**Language:** Java  
**Problem:** [Integer to Roman](https://leetcode.com/problems/integer-to-roman/)

## Problem Overview

The objective is to convert a given integer into its corresponding Roman numeral representation.

Roman numerals use seven basic symbols:

| Symbol | Value |
|---|---:|
| I | 1 |
| V | 5 |
| X | 10 |
| L | 50 |
| C | 100 |
| D | 500 |
| M | 1000 |

Six special subtractive combinations are also used:

| Value | Roman Numeral |
|---:|---|
| 4 | IV |
| 9 | IX |
| 40 | XL |
| 90 | XC |
| 400 | CD |
| 900 | CM |

The conversion must follow the Roman numeral rules, using valid symbols and subtractive combinations.

## Example 1

**Input:**

```text
num = 3749
```

**Output:**

```text
"MMMDCCXLIX"
```

**Explanation:**

- 3000 = MMM
- 700 = DCC
- 40 = XL
- 9 = IX

Therefore:

3749 = MMM + DCC + XL + IX

Result: MMMDCCXLIX

## Example 2

**Input:**

```text
num = 58
```

**Output:**

```text
"LVIII"
```

**Explanation:**

- 50 = L
- 8 = VIII

## Example 3

**Input:**

```text
num = 1994
```

**Output:**

```text
"MCMXCIV"
```

**Explanation:**

- 1000 = M
- 900 = CM
- 90 = XC
- 4 = IV

## Solution Approach

The problem is solved using the Greedy Algorithm.

1. Create an integer array containing Roman numeral values in descending order.
2. Create a corresponding string array containing Roman symbols.
3. Use a `StringBuilder` to construct the resulting Roman numeral.
4. Iterate through the integer values using a `for` loop.
5. Check whether the remaining number is greater than or equal to the current value.
6. Append the corresponding Roman symbol using `append()`.
7. Subtract the selected value from the remaining number.
8. Repeat while the remaining number is greater than or equal to the current value.
9. Continue until all values have been processed.
10. Convert the `StringBuilder` into a string and return the result.

## Java Solution

```java
class Solution {
    public String intToRoman(int num) {

        int[] values = {
            1000, 900, 500, 400, 100, 90, 50,
            40, 10, 9, 5, 4, 1
        };

        String[] symbols = {
            "M", "CM", "D", "CD", "C", "XC", "L",
            "XL", "X", "IX", "V", "IV", "I"
        };

        StringBuilder roman = new StringBuilder();

        for (int i = 0; i < values.length; i++) {

            while (num >= values[i]) {

                roman.append(symbols[i]);

                num -= values[i];
            }
        }

        return roman.toString();
    }
}
```

## Code Explanation

**1. Create the Integer Values Array**

```java
int[] values = {
    1000, 900, 500, 400, 100, 90, 50,
    40, 10, 9, 5, 4, 1
};
```

Stores the Roman numeral integer values in descending order.

**2. Create the Roman Symbols Array**

```java
String[] symbols = {
    "M", "CM", "D", "CD", "C", "XC", "L",
    "XL", "X", "IX", "V", "IV", "I"
};
```

Stores the corresponding Roman symbols.

Both arrays use the same index to associate each integer value with its Roman symbol.

**3. Create a StringBuilder**

```java
StringBuilder roman = new StringBuilder();
```

Creates an empty mutable string that stores the Roman numeral result.

**4. Iterate Through the Values**

```java
for (int i = 0; i < values.length; i++)
```

Visits each Roman numeral value from largest to smallest.

**5. Check the Remaining Number**

```java
while (num >= values[i])
```

Checks whether the remaining number is greater than or equal to the current Roman numeral value.

**6. Append the Roman Symbol**

```java
roman.append(symbols[i]);
```

Adds the corresponding Roman symbol to the result.

**7. Subtract the Selected Value**

```java
num -= values[i];
```

Subtracts the selected Roman numeral value from the remaining integer.

**8. Return the Roman Numeral**

```java
return roman.toString();
```

Converts the `StringBuilder` into a string and returns the final Roman numeral.

## Dry Run

Input:

```text
num = 3749
```

Initial values:

- `num = 3749`
- `roman = ""`

| Roman Value | Operation | Remaining Number | Roman Result |
|---:|---|---:|---|
| 1000 | Append M three times | 749 | MMM |
| 900 | Skip | 749 | MMM |
| 500 | Append D | 249 | MMMD |
| 400 | Skip | 249 | MMMD |
| 100 | Append C twice | 49 | MMMDCC |
| 90 | Skip | 49 | MMMDCC |
| 50 | Skip | 49 | MMMDCC |
| 40 | Append XL | 9 | MMMDCCXL |
| 10 | Skip | 9 | MMMDCCXL |
| 9 | Append IX | 0 | MMMDCCXLIX |

Final Output:

```text
MMMDCCXLIX
```

## Complexity Analysis

- **Time Complexity:** O(1) — the algorithm processes a fixed set of 13 Roman numeral values, and the input is bounded by 3999.
- **Auxiliary Space:** O(1) — the arrays and additional working variables require constant space. The output length is also bounded by the input constraints.

## Concepts Learned

- Arrays
- String arrays
- Array indexing
- Greedy Algorithm
- `for` loops
- `while` loops
- `StringBuilder`
- `append()`
- `toString()`
- Roman numeral symbols
- Subtractive notation
- Number decomposition

## Key Takeaways

- Roman numerals use seven basic symbols and six special subtractive combinations.
- Values are processed in descending order to construct the correct Roman numeral.
- The Greedy Algorithm selects the largest valid value at each step.
- Parallel arrays can store related values and symbols using matching indexes.
- `StringBuilder` efficiently constructs strings through repeated appending.
- Subtracting each selected value gradually reduces the remaining integer to zero.
