
# Java Stdin and Stdout II

**Platform:** HackerRank  
**Track:** Java  
**Category:** Introduction  
**Language:** Java 7  
**Problem:** [Java Stdin and Stdout II](https://www.hackerrank.com/challenges/java-stdin-stdout/problem)

## Problem Overview

The objective is to read an integer, a double, and a String from standard input (stdin), then print the values in the required order.

The output must contain three lines:

1. `String: ` followed by the input String.
2. `Double: ` followed by the input double.
3. `Int: ` followed by the input integer.

## Sample Input

```text
42
3.1415
Welcome to HackerRank's Java tutorials!
```

## Sample Output

```text
String: Welcome to HackerRank's Java tutorials!
Double: 3.1415
Int: 42
```

## Solution Approach

1. Create a Scanner object to read standard input.
2. Read the integer using `nextInt()`.
3. Read the decimal number using `nextDouble()`.
4. Use `nextLine()` to consume the leftover line separator.
5. Read the complete String using another `nextLine()`.
6. Print the String, double, and integer in the specified order.

## Java Solution

```java
import java.util.Scanner;

public class Solution {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int i = scan.nextInt();
        double d = scan.nextDouble();

        scan.nextLine();

        String s = scan.nextLine();

        System.out.println("String: " + s);
        System.out.println("Double: " + d);
        System.out.println("Int: " + i);
    }
}
```

## Understanding the Important Concept: nextLine()

Scanner methods such as `nextInt()` and `nextDouble()` read tokens but leave the remaining line separator in the input stream.

Calling `nextLine()` immediately afterward consumes the remainder of the current line.

A second `nextLine()` reads the actual String input.

This is important when reading a complete line of text after numeric input.

## Dry Run

| Statement | Variable | Value |
|---|---|---|
| `scan.nextInt()` | `i` | 42 |
| `scan.nextDouble()` | `d` | 3.1415 |
| `scan.nextLine()` | — | Consumes leftover line separator |
| `scan.nextLine()` | `s` | Welcome to HackerRank's Java tutorials! |

## Complexity Analysis

- **Time Complexity:** O(n), where n is the length of the input String.
- **Auxiliary Space:** O(n), because the String is stored in memory.

## Concepts Learned

- Java Scanner class
- Standard Input (`System.in`)
- Integer data type (`int`)
- Double data type (`double`)
- String data type
- `nextInt()`
- `nextDouble()`
- `nextLine()`
- Input buffer and line separators
- String concatenation
- Standard Output (`System.out`)
