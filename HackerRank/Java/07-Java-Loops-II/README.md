# Java Loops II

**Platform:** HackerRank  
**Track:** Java  
**Category:** Introduction  
**Problem:** [Java Loops II](https://www.hackerrank.com/challenges/java-loops/problem)  
**Language:** Java  
**Difficulty:** Easy

## Problem Overview

Given three integers `a`, `b`, and `n`, generate a mathematical series containing `n` terms.

Each term is calculated by adding the previous result to the next power-of-2 multiple of `b`.

The series is:

\[
a+2^0b,\quad a+2^0b+2^1b,\quad \ldots
\]

Each query must produce one line of space-separated integers.

## Example

**Input:**

```text
2
0 2 10
5 3 5
```

**Output:**

```text
2 6 14 30 62 126 254 510 1022 2046
8 14 26 50 98
```

## Solution Approach

The problem can be solved using nested `for` loops.

1. Read the number of queries `t`.
2. For each query, read `a`, `b`, and `n`.
3. Initialize `current = a`.
4. Initialize `power = 1`, representing \(2^0\).
5. Repeat the inner loop `n` times.
6. Calculate the next term using `current += power * b`.
7. Double the power using `power *= 2`.
8. Print all terms on one line.

## Java Solution

```java
import java.util.*;
import java.io.*;

class Solution {
    public static void main(String[] argh) {

        Scanner in = new Scanner(System.in);

        int t = in.nextInt();

        for (int i = 0; i < t; i++) {

            int a = in.nextInt();
            int b = in.nextInt();
            int n = in.nextInt();

            int current = a;
            int power = 1;

            for (int j = 0; j < n; j++) {

                current += power * b;

                System.out.print(current);

                if (j < n - 1) {
                    System.out.print(" ");
                }

                power *= 2;
            }

            System.out.println();
        }

        in.close();
    }
}
```

## Code Explanation

### 1. Reading the Number of Queries

```java
int t = in.nextInt();
```

Reads how many queries need to be processed.

### 2. Initializing Variables

```java
int current = a;
int power = 1;
```

- `current` stores the current calculated term.
- `power` stores the current power of 2.

### 3. Calculating the Series

```java
current += power * b;
```

Adds the current power multiplied by `b` to the previous result.

### 4. Updating the Power

```java
power *= 2;
```

Doubles the power for the next iteration.

### 5. Printing the Series

```java
System.out.print(current);
```

Prints each term on the same line.

A space is printed between terms, and `println()` moves to the next line after each query.

## Complexity Analysis

**Time Complexity: O(n) per query**

The inner loop executes exactly `n` times.

**Auxiliary Space Complexity: O(1)**

Only a fixed number of integer variables are used.

## Key Concepts Learned

- Nested `for` loops
- Multiple queries using loops
- Mathematical series
- Powers of 2
- Iterative calculations
- Compound assignment operators (`+=`, `*=`)
- Standard input using `Scanner`
- Standard output using `System.out.print()`

## Key Takeaway

A mathematical sequence can be generated efficiently using iterative calculations. Instead of recalculating powers or sums from scratch, we can update the previous result and double the multiplier at each iteration.
