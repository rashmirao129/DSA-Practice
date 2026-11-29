
# 0006. Zigzag Conversion

**Platform:** LeetCode  
**Problem Link:** [Zigzag Conversion](https://leetcode.com/problems/zigzag-conversion/)  
**Problem Number:** 6  
**Difficulty:** Medium  
**Topic:** Strings, StringBuilder, Simulation  
**Language:** Java

---

## Problem Description

The string `s` is written in a zigzag pattern using a given number of rows, `numRows`.

After arranging the characters in the zigzag pattern, read the characters row by row and return the resulting string.

The goal is to simulate the zigzag arrangement and construct the converted string.

## Examples

### Example 1

**Input:**

```text
s = "PAYPALISHIRING"
numRows = 3
```

**Zigzag Pattern:**

```text
P   A   H   N
A P L S I I G
Y   I   R
```

**Output:**

```text
"PAHNAPLSIIGYIR"
```

**Explanation:**

Reading the characters row by row:

```text
Row 1: PAHN
Row 2: APLSIIG
Row 3: YIR
```

Combining the rows produces:

```text
PAHNAPLSIIGYIR
```

### Example 2

**Input:**

```text
s = "PAYPALISHIRING"
numRows = 4
```

**Zigzag Pattern:**

```text
P     I    N
A   L S  I G
Y A   H R
P     I
```

**Output:**

```text
"PINALSIGYAHRPI"
```

**Explanation:**

Reading the characters row by row:

```text
Row 1: PIN
Row 2: ALSIG
Row 3: YAHR
Row 4: PI
```

Combining the rows produces:

```text
PINALSIGYAHRPI
```

### Example 3

**Input:**

```text
s = "A"
numRows = 1
```

**Output:**

```text
"A"
```

**Explanation:**

Since there is only one row, the original string remains unchanged.

## Approach: Row Simulation

The solution uses a technique called Row Simulation.

Instead of calculating the position of every character mathematically, we simulate how characters move between rows.

The main idea is:

- Create one `StringBuilder` for each row.
- Start placing characters from the first row.
- Move downward until reaching the last row.
- Reverse direction and move upward.
- Continue alternating directions until all characters are processed.
- Combine all rows to produce the final string.

### Step 1: Handle Special Cases

```java
if (numRows == 1 || numRows >= s.length()) {
    return s;
}
```

If there is only one row, or the number of rows is greater than or equal to the number of characters, the original string is returned.

No zigzag rearrangement is necessary.

### Step 2: Create StringBuilder Array

```java
StringBuilder[] rows = new StringBuilder[numRows];

for (int i = 0; i < numRows; i++) {
    rows[i] = new StringBuilder();
}
```

An array of `StringBuilder` objects is created to store characters belonging to each row.

Each row has its own StringBuilder.

### Step 3: Initialize Movement Variables

```java
int currentRow = 0;
boolean goingDown = false;
```

- `currentRow` stores the current row index.
- `goingDown` determines the direction of movement.

`true` represents downward movement, while `false` represents upward movement.

### Step 4: Process Each Character

```java
for (int i = 0; i < s.length(); i++) {
    char currentChar = s.charAt(i);
    rows[currentRow].append(currentChar);
}
```

Every character is retrieved using `charAt()` and added to its appropriate row using `append()`.

### Step 5: Reverse Direction

```java
if (currentRow == 0 || currentRow == numRows - 1) {
    goingDown = !goingDown;
}
```

The direction changes whenever we reach:

- The first row (`0`).
- The last row (`numRows - 1`).

The `!` operator reverses the Boolean value.

### Step 6: Move to the Next Row

```java
currentRow += goingDown ? 1 : -1;
```

The ternary operator determines the direction:

- If `goingDown` is `true`, increment the row by 1.
- If `goingDown` is `false`, decrement the row by 1.

### Step 7: Combine All Rows

```java
StringBuilder result = new StringBuilder();

for (StringBuilder row : rows) {
    result.append(row);
}
```

Each row is appended to the result in order, from the first row to the last row.

Finally:

```java
return result.toString();
```

Converts the StringBuilder into a String and returns the result.

## Java Solution

```java
class Solution {
    public String convert(String s, int numRows) {

        // Handle special cases
        if (numRows == 1 || numRows >= s.length()) {
            return s;
        }

        // Create one StringBuilder for each row
        StringBuilder[] rows = new StringBuilder[numRows];

        for (int i = 0; i < numRows; i++) {
            rows[i] = new StringBuilder();
        }

        int currentRow = 0;
        boolean goingDown = false;

        // Place each character into its appropriate row
        for (int i = 0; i < s.length(); i++) {

            char currentChar = s.charAt(i);

            rows[currentRow].append(currentChar);

            // Reverse direction at the first and last rows
            if (currentRow == 0 || currentRow == numRows - 1) {
                goingDown = !goingDown;
            }

            // Move to the next row
            currentRow += goingDown ? 1 : -1;
        }

        // Combine all rows
        StringBuilder result = new StringBuilder();

        for (StringBuilder row : rows) {
            result.append(row);
        }

        return result.toString();
    }
}
```

## Code Explanation

### 1. StringBuilder

```java
StringBuilder[] rows = new StringBuilder[numRows];
```

Creates an array that stores StringBuilder objects.

Each StringBuilder represents one row of the zigzag pattern.

### 2. append()

```java
rows[currentRow].append(currentChar);
```

Adds the current character to the StringBuilder associated with the current row.

### 3. Boolean Variable

```java
boolean goingDown = false;
```

Controls whether characters should move downward or upward.

A Boolean variable stores either `true` or `false`.

### 4. NOT Operator

```java
goingDown = !goingDown;
```

Reverses the Boolean value.

- `true` becomes `false`.
- `false` becomes `true`.

This changes the movement direction.

### 5. Ternary Operator

```java
currentRow += goingDown ? 1 : -1;
```

The ternary operator selects a value based on a condition.

Its general syntax is:

`condition ? valueIfTrue : valueIfFalse`

Here, the row increases by 1 when moving downward and decreases by 1 when moving upward.

### 6. Enhanced For Loop

```java
for (StringBuilder row : rows) {
    result.append(row);
}
```

The enhanced for loop visits each StringBuilder in the array and appends its contents to the final result.

### 7. toString()

```java
return result.toString();
```

Converts the final StringBuilder into a regular String.

## Dry Run – Example 1

**Input:**

```text
s = "PAYPALISHIRING"
numRows = 3
```

Initial values:

```java
currentRow = 0;
goingDown = false;
```

### Character Placement

| Character | Current Row | Direction After Boundary Check |
|---|---:|---|
| P | 0 | Down |
| A | 1 | Down |
| Y | 2 | Up |
| P | 1 | Up |
| A | 0 | Down |
| L | 1 | Down |
| I | 2 | Up |
| S | 1 | Up |
| H | 0 | Down |
| I | 1 | Down |
| R | 2 | Up |
| I | 1 | Up |
| N | 0 | Down |

The row movement follows this sequence:

```text
0 → 1 → 2 → 1 → 0 → 1 → 2 → 1 → 0 → 1 → 2 → 1 → 0
```

### Final Row Contents

```text
Row 0: PAHN
Row 1: APLSIIG
Row 2: YIR
```

Combining the rows:

```text
PAHN + APLSIIG + YIR
```

**Output:**

```text
"PAHNAPLSIIGYIR"
```

## Dry Run – Example 2

**Input:**

```text
s = "PAYPALISHIRING"
numRows = 4
```

The row movement follows this sequence:

```text
0 → 1 → 2 → 3 → 2 → 1 → 0 → 1 → 2 → 3 → 2 → 1 → 0
```

### Final Row Contents

```text
Row 0: PIN
Row 1: ALSIG
Row 2: YAHR
Row 3: PI
```

Combining the rows:

```text
PIN + ALSIG + YAHR + PI
```

**Output:**

```text
"PINALSIGYAHRPI"
```

## Complexity Analysis

**Time Complexity: O(n)**

Every character is processed once and appended once to a row. Combining all rows also takes linear time.

**Auxiliary Space Complexity: O(n)**

The StringBuilder objects collectively store all characters, and the final result requires additional storage proportional to the input length.

Here, `n` represents the length of the input string.

## Edge Cases

- Only one row (`numRows = 1`).
- Number of rows equals the string length.
- Number of rows exceeds the string length.
- A single-character string.
- A string with fewer characters than the requested number of rows.
- A string containing uppercase letters, lowercase letters, commas, and periods.

## Key Concepts Learned

- String manipulation
- StringBuilder
- StringBuilder arrays
- `append()`
- `toString()`
- `charAt()`
- Boolean variables
- NOT operator (`!`)
- OR operator (`||`)
- Ternary operator (`? :`)
- Enhanced for loop
- Row Simulation
- Direction tracking

## Key Takeaway

The important idea behind Zigzag Conversion is to simulate the movement of characters between rows.

We move downward until reaching the last row, reverse direction, and then move upward until reaching the first row.

By using an array of StringBuilder objects, we can efficiently store the characters in their respective rows and combine them to generate the final converted string.

This approach achieves O(n) time complexity and O(n) auxiliary space complexity.
