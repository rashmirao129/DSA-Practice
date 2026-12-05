
# Java Datatypes

**Platform:** [HackerRank](https://www.hackerrank.com/challenges/java-datatypes/problem)  
**Track:** Java  
**Category:** Introduction  
**Language:** Java 7  
**Problem:** [Java Datatypes](https://www.hackerrank.com/challenges/java-datatypes/problem)

## Problem Overview

Java provides four primitive integer data types that can store different ranges of integer values:

- `byte` – 8-bit signed integer
- `short` – 16-bit signed integer
- `int` – 32-bit signed integer
- `long` – 64-bit signed integer

The objective is to determine which of these primitive data types can properly store a given integer.

If the number exceeds the range of all four data types, print that it cannot be fitted anywhere.

## Sample Input

```text
5
-150
150000
1500000000
213333333333333333333333333333333333
-100000000000000
```

## Sample Output

```text
-150 can be fitted in:
* short
* int
* long
150000 can be fitted in:
* int
* long
1500000000 can be fitted in:
* int
* long
213333333333333333333333333333333333 can't be fitted anywhere.
-100000000000000 can be fitted in:
* long
```

## Solution Approach

1. Read the number of test cases using `Scanner`.
2. Read each integer using `nextLong()`.
3. Check whether the number falls within the range of a `byte`.
4. Check whether it falls within the range of a `short`.
5. Repeat the range check for an `int`.
6. Print `long` because a successfully parsed value is guaranteed to fit within the long range.
7. Use `try-catch` to handle numbers that exceed the maximum or minimum range of a `long`.

## Java Solution

```java
import java.util.*;
import java.io.*;

class Solution {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        for (int i = 0; i < t; i++) {

            try {
                long x = sc.nextLong();

                System.out.println(x + " can be fitted in:");

                if (x >= Byte.MIN_VALUE && x <= Byte.MAX_VALUE) {
                    System.out.println("* byte");
                }

                if (x >= Short.MIN_VALUE && x <= Short.MAX_VALUE) {
                    System.out.println("* short");
                }

                if (x >= Integer.MIN_VALUE && x <= Integer.MAX_VALUE) {
                    System.out.println("* int");
                }

                System.out.println("* long");

            } catch (Exception e) {
                System.out.println(sc.next() + " can't be fitted anywhere.");
            }
        }

        sc.close();
    }
}
```

## Understanding the Important Concepts

### 1. Java Primitive Integer Data Types

Java provides four integer data types with different storage capacities.

| Data Type | Size | Minimum Value | Maximum Value |
|---|---|---:|---:|
| byte | 8 bits | -128 | 127 |
| short | 16 bits | -32,768 | 32,767 |
| int | 32 bits | -2,147,483,648 | 2,147,483,647 |
| long | 64 bits | -9,223,372,036,854,775,808 | 9,223,372,036,854,775,807 |

### 2. MIN_VALUE and MAX_VALUE

Java provides predefined constants to access the minimum and maximum values of primitive numeric types.

Examples:

```java
Byte.MIN_VALUE
Byte.MAX_VALUE

Short.MIN_VALUE
Short.MAX_VALUE

Integer.MIN_VALUE
Integer.MAX_VALUE

Long.MIN_VALUE
Long.MAX_VALUE
```

These constants help check whether a number falls within a particular data type's range.

### 3. Why Are Separate if Statements Used?

The program uses separate `if` statements instead of `else if`.

This is because one number can fit into multiple data types.

For example, `150` cannot fit into a byte, but it can fit into a short, int, and long.

Separate conditions allow the program to print every suitable data type.

### 4. Why Is long Used to Read the Input?

```java
long x = sc.nextLong();
```

An `int` cannot store numbers larger than 2,147,483,647.

A `long` can store much larger integer values, so it is used to read the input before checking the smaller data types.

### 5. Understanding try-catch

Some input numbers may exceed the range of a `long`.

When `nextLong()` encounters such a number, Java throws an `InputMismatchException`.

The `catch` block handles this exception:

```java
catch (Exception e) {
    System.out.println(sc.next() + " can't be fitted anywhere.");
}
```

The `sc.next()` statement retrieves the input token that could not be converted into a long value.

The program then prints the required message and continues with the remaining test cases.

## Dry Run

Consider the following input values:

| Input Number | byte | short | int | long |
|---:|:---:|:---:|:---:|:---:|
| -150 | No | Yes | Yes | Yes |
| 150000 | No | No | Yes | Yes |
| 1500000000 | No | No | Yes | Yes |
| 213333333333333333333333333333333333 | No | No | No | No |
| -100000000000000 | No | No | No | Yes |

For example, consider `-150`.

1. It is outside the byte range (-128 to 127).
2. It falls within the short range.
3. It also falls within the int range.
4. It falls within the long range.

Therefore, the output is:

```text
-150 can be fitted in:
* short
* int
* long
```

## Complexity Analysis

- **Time Complexity:** O(t), where t is the number of test cases. Each test case requires a fixed number of range comparisons.
- **Auxiliary Space:** O(1), excluding input storage and Scanner buffering.

## Concepts Learned

- Java Primitive Data Types
- Signed Integer Representation
- Byte, Short, Int and Long
- Integer Minimum and Maximum Ranges
- Scanner Class
- `nextInt()`
- `nextLong()`
- `MIN_VALUE`
- `MAX_VALUE`
- Conditional Statements (`if`)
- Logical AND Operator (`&&`)
- Exception Handling (`try-catch`)
- InputMismatchException
- Standard Input (`System.in`)
- Standard Output (`System.out`)
