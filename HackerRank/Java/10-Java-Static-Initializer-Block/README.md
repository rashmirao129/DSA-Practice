# Java Static Initializer Block

**Platform:** HackerRank  
**Track:** Java  
**Category:** Introduction  
**Problem:** [Java Static Initializer Block](https://www.hackerrank.com/challenges/java-static-initializer-block/problem)

## Problem Overview

The objective is to understand Java static initialization blocks.

Given the breadth and height of a parallelogram, calculate and print its area.

If either value is less than or equal to zero, print:

`java.lang.Exception: Breadth and height must be positive`

## Solution Approach

1. Declare static variables `B` and `H` to store the breadth and height.
2. Initialize a boolean variable `flag` to `true`.
3. Use a static initialization block to read the input values.
4. Check whether either value is less than or equal to zero.
5. If either value is invalid, set `flag` to `false` and print the required exception message.
6. Calculate and print the area only if `flag` is `true`.

## Java Solution

```java
import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    static int B;
    static int H;
    static boolean flag = true;

    static {
        Scanner sc = new Scanner(System.in);

        B = sc.nextInt();
        H = sc.nextInt();

        if (B <= 0 || H <= 0) {
            flag = false;
            System.out.println("java.lang.Exception: Breadth and height must be positive");
        }
    }

    public static void main(String[] args) {
        if (flag) {
            int area = B * H;
            System.out.print(area);
        }
    }
}
```

## Output

**Sample Input 1**

```text
1
3
```

**Sample Output 1**

```text
3
```

**Sample Input 2**

```text
-1
2
```

**Sample Output 2**

```text
java.lang.Exception: Breadth and height must be positive
```

## Complexity Analysis

- **Time Complexity:** O(1) — a fixed number of statements are executed.
- **Auxiliary Space:** O(1) — no additional data structures are used.

## Concepts Learned

- Java static initialization blocks
- Static variables
- `Scanner`
- Boolean variables
- Logical OR operator (`||`)
- Conditional statements
- Standard output (`System.out`)
