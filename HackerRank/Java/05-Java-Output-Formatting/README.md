
# Java Output Formatting

**Platform:** HackerRank  
**Track:** Java  
**Category:** Introduction  
**Problem:** [Java Output Formatting](https://www.hackerrank.com/challenges/java-output-formatting/problem)

## Problem Overview

The objective is to read three String and integer pairs and display them in a formatted two-column output.

Requirements:

1. Left-justify each String within a 15-character field.
2. Display each integer using exactly three digits.
3. Add leading zeroes when an integer contains fewer than three digits.
4. Print separator lines before and after the formatted output.

## Sample Input

```text
java 100
cpp 65
python 50
```

## Sample Output

```text
================================
java           100
cpp            065
python         050
================================
```

## Solution Approach

1. Create a Scanner object to read standard input.
2. Print the opening separator.
3. Use a for loop to process exactly three input records.
4. Read the String using `next()`.
5. Read the integer using `nextInt()`.
6. Use `System.out.printf()` to format both values.
7. Print the closing separator.

## Java Solution

```java
import java.util.Scanner;

public class Solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("================================");

        for (int i = 0; i < 3; i++) {
            String s1 = sc.next();
            int x = sc.nextInt();

            System.out.printf("%-15s%03d%n", s1, x);
        }

        System.out.println("================================");

        sc.close();
    }
}
```

## Understanding the Format Specifiers

### %-15s

- `%` starts a format specifier.
- `-` left-justifies the String.
- `15` specifies a minimum field width of 15 characters.
- `s` represents a String.

### %03d

- `%` starts a format specifier.
- `0` specifies zero padding.
- `3` specifies a minimum width of three digits.
- `d` represents an integer.

### %n

Prints a platform-independent line separator.

## Dry Run

For the input:

```text
java 100
cpp 65
python 50
```

| String | Integer | Formatted output |
|---|---:|---|
| java | 100 | java + spaces + 100 |
| cpp | 65 | cpp + spaces + 065 |
| python | 50 | python + spaces + 050 |

## Complexity Analysis

- **Time Complexity:** O(1) relative to input size for the fixed three records; formatting work is also proportional to the output length.
- **Auxiliary Space:** O(1), excluding input and output storage.

## Concepts Learned

- Scanner class
- String and integer input
- `System.out.printf()`
- Format specifiers (`%s`, `%d`, `%n`)
- Left justification (`-`)
- Field width (`15`)
- Zero padding (`0`)
- Integer formatting (`03d`)
- For loops
