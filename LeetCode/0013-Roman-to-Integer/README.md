
# 0013. Roman to Integer

**Platform:** LeetCode  
**Problem Link:** [Roman to Integer](https://leetcode.com/problems/roman-to-integer/)  
**Problem Number:** 13  
**Difficulty:** Easy  
**Topic:** Strings, Hashing, Simulation  
**Language:** Java

---

## Problem Description

Given a Roman numeral represented as a string `s`, convert it into an integer.

Roman numerals use seven different symbols:

| Symbol | Integer Value |
|---|---:|
| I | 1 |
| V | 5 |
| X | 10 |
| L | 50 |
| C | 100 |
| D | 500 |
| M | 1000 |

Roman numerals are generally written from largest to smallest value, from left to right.

However, there are six special combinations in which a smaller value appears before a larger value. In these cases, the smaller value must be subtracted instead of added.

### Subtraction Rules

| Combination | Calculation | Result |
|---|---|---:|
| IV | 5 - 1 | 4 |
| IX | 10 - 1 | 9 |
| XL | 50 - 10 | 40 |
| XC | 100 - 10 | 90 |
| CD | 500 - 100 | 400 |
| CM | 1000 - 100 | 900 |

The task is to convert the given valid Roman numeral into its corresponding integer.

## Examples

### Example 1

**Input:**

```text
s = "III"
```

**Output:**

```text
3
```

**Explanation:**

Each `I` represents 1.

`III = 1 + 1 + 1 = 3`

### Example 2

**Input:**

```text
s = "LVIII"
```

**Output:**

```text
58
```

**Explanation:**

`L = 50`, `V = 5`, and `III = 3`.

`LVIII = 50 + 5 + 1 + 1 + 1 = 58`

### Example 3

**Input:**

```text
s = "MCMXCIV"
```

**Output:**

```text
1994
```

**Explanation:**

The Roman numeral can be divided into:

- M = 1000
- CM = 900
- XC = 90
- IV = 4

`1000 + 900 + 90 + 4 = 1994`

## Approach: Single Pass with Conditional Addition and Subtraction

The solution uses a single traversal of the Roman numeral string.

Instead of treating every symbol as an addition, we compare the current symbol's value with the next symbol's value.

The main idea is:

- If the current symbol is smaller than the next symbol, subtract its value.
- Otherwise, add its value to the total.

This handles both normal Roman numeral combinations and special subtraction combinations.

### Step 1: Initialize the Total

```java
int total = 0;
```

The `total` variable stores the calculated integer value of the Roman numeral.

### Step 2: Traverse the String

```java
for (int i = 0; i < s.length(); i++)
```

The loop visits each character in the input string using its index.

### Step 3: Get the Current Symbol's Value

```java
int current = romanValue(s.charAt(i));
```

- `s.charAt(i)` retrieves the current Roman numeral character.
- `romanValue()` converts that character into its integer value.
- The resulting value is stored in `current`.

### Step 4: Check the Next Character

```java
if (i + 1 < s.length() &&
    current < romanValue(s.charAt(i + 1)))
```

Two conditions are checked:

1. `i + 1 < s.length()` ensures that a next character exists.
2. `current < romanValue(s.charAt(i + 1))` checks whether the current symbol has a smaller value than the next symbol.

The `&&` operator means both conditions must be true.

If both conditions are satisfied, the current value is subtracted:

```java
total -= current;
```

Otherwise, the current value is added:

```java
total += current;
```

### Step 5: Return the Result

```java
return total;
```

After processing all characters, the accumulated integer value is returned.

### Step 6: Convert Roman Symbols into Integer Values

A helper method is used to map every Roman numeral symbol to its corresponding integer.

```java
private int romanValue(char ch) {
    switch (ch) {
        case 'I':
            return 1;
        case 'V':
            return 5;
        case 'X':
            return 10;
        case 'L':
            return 50;
        case 'C':
            return 100;
        case 'D':
            return 500;
        case 'M':
            return 1000;
        default:
            return 0;
    }
}
```

The `switch` statement checks the character and returns its corresponding numeric value.

The input is guaranteed to contain valid Roman numerals, so the default case is only a fallback.

## Java Solution

```java
class Solution {
    public int romanToInt(String s) {
        int total = 0;

        for (int i = 0; i < s.length(); i++) {
            int current = romanValue(s.charAt(i));

            if (i + 1 < s.length() &&
                current < romanValue(s.charAt(i + 1))) {
                total -= current;
            } else {
                total += current;
            }
        }

        return total;
    }

    private int romanValue(char ch) {
        switch (ch) {
            case 'I':
                return 1;
            case 'V':
                return 5;
            case 'X':
                return 10;
            case 'L':
                return 50;
            case 'C':
                return 100;
            case 'D':
                return 500;
            case 'M':
                return 1000;
            default:
                return 0;
        }
    }
}
```

## Code Explanation

### 1. Initialize the Total

```java
int total = 0;
```

Creates an integer variable to accumulate the converted value.

### 2. Iterate Through the String

```java
for (int i = 0; i < s.length(); i++)
```

The loop processes every character from the beginning to the end of the Roman numeral.

### 3. Retrieve the Current Value

```java
int current = romanValue(s.charAt(i));
```

Retrieves the current character and converts it into its corresponding integer value using the helper method.

### 4. Check for Subtraction

```java
if (i + 1 < s.length() &&
    current < romanValue(s.charAt(i + 1)))
```

Checks whether the current symbol has a smaller value than the next symbol.

For example, in `IV`:

- Current symbol: I = 1
- Next symbol: V = 5
- Since 1 is smaller than 5, subtract 1.

```java
total -= current;
```

### 5. Perform Addition

```java
else {
    total += current;
}
```

If the current symbol is greater than or equal to the next symbol, its value is added to the total.

### 6. Return the Final Value

```java
return total;
```

Returns the calculated integer after processing all characters.

### 7. Roman Value Helper Method

```java
private int romanValue(char ch)
```

This method accepts one character and returns its corresponding integer value.

The `switch` statement makes it straightforward to map the seven Roman numeral symbols.

## Dry Run – Example 1

**Input:**

```text
s = "III"
```

Initial value:

```java
total = 0;
```

| Index | Current Symbol | Current Value | Next Value | Operation | Total |
|---:|---|---:|---:|---|---:|
| 0 | I | 1 | 1 | Add 1 | 1 |
| 1 | I | 1 | 1 | Add 1 | 2 |
| 2 | I | 1 | No next symbol | Add 1 | 3 |

The final character has no next character, so its value is added.

**Output:**

```text
3
```

## Dry Run – Example 2

**Input:**

```text
s = "LVIII"
```

Initial value:

```java
total = 0;
```

| Index | Current Symbol | Current Value | Next Value | Operation | Total |
|---:|---|---:|---:|---|---:|
| 0 | L | 50 | 5 | Add 50 | 50 |
| 1 | V | 5 | 1 | Add 5 | 55 |
| 2 | I | 1 | 1 | Add 1 | 56 |
| 3 | I | 1 | 1 | Add 1 | 57 |
| 4 | I | 1 | No next symbol | Add 1 | 58 |

**Output:**

```text
58
```

## Dry Run – Example 3

**Input:**

```text
s = "MCMXCIV"
```

Initial value:

```java
total = 0;
```

| Index | Current Symbol | Current Value | Next Value | Operation | Total |
|---:|---|---:|---:|---|---:|
| 0 | M | 1000 | 100 | Add 1000 | 1000 |
| 1 | C | 100 | 1000 | Subtract 100 | 900 |
| 2 | M | 1000 | 10 | Add 1000 | 1900 |
| 3 | X | 10 | 100 | Subtract 10 | 1890 |
| 4 | C | 100 | 1 | Add 100 | 1990 |
| 5 | I | 1 | 5 | Subtract 1 | 1989 |
| 6 | V | 5 | No next symbol | Add 5 | 1994 |

**Output:**

```text
1994
```

The subtraction rule correctly handles the combinations `CM`, `XC`, and `IV`.

## Complexity Analysis

**Time Complexity: O(n)**

The solution traverses the Roman numeral string once.

Each character is processed using a constant amount of work, including the switch-based value lookup.

Therefore, the overall time complexity is O(n).

**Auxiliary Space Complexity: O(1)**

Only a fixed number of variables are used, regardless of the input string length.

The helper method does not create any additional data structures.

Here, `n` represents the length of the Roman numeral string.

## Edge Cases

- A single-symbol Roman numeral, such as `I`.
- Repeated symbols, such as `III`.
- A subtraction combination, such as `IV`.
- Multiple subtraction combinations, such as `MCMXCIV`.
- A Roman numeral containing only symbols with values added together.
- The largest valid Roman numeral, `MMMCMXCIX` (3999).

## Key Concepts Learned

- String traversal
- Character indexing
- `String.charAt()`
- `String.length()`
- Integer variables
- Conditional statements (`if-else`)
- Logical AND operator (`&&`)
- Comparison operator (`<`)
- Addition assignment operator (`+=`)
- Subtraction assignment operator (`-=`)
- `switch` statement
- Helper methods
- Roman numeral conversion
- Single-pass algorithm

## Key Takeaway

The important idea behind Roman to Integer is to compare the value of the current symbol with the next symbol.

If the current value is smaller, subtract it. Otherwise, add it.

By applying this rule while traversing the string once, we can efficiently convert a valid Roman numeral into an integer.

This solution achieves O(n) time complexity and O(1) auxiliary space.
