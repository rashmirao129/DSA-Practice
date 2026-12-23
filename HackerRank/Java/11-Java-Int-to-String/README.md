# Java Int to String

**Platform:** HackerRank  
**Track:** Java  
**Category:** Introduction  
**Problem:** [Java Int to String](https://www.hackerrank.com/challenges/java-int-to-string/problem)

## Problem Overview

The objective is to practice converting an integer into a string using Java.

Given an integer `n`, convert it into a string `s`.

The program checks whether the converted string can be parsed back into the original integer.

If the conversion is successful, print `Good job`. Otherwise, print `Wrong answer`.

## Solution Approach

1. Read an integer `n` using `Scanner`.
2. Use `Integer.toString(n)` to convert the integer into a string.
3. Store the converted value in a String variable `s`.
4. Use `Integer.parseInt(s)` to convert the string back into an integer.
5. Compare the converted integer with the original value.
6. Print `Good job` if both values are equal; otherwise, print `Wrong answer`.

## Java Solution

```java
import java.util.*;
import java.security.*;

public class Solution {

    public static void main(String[] args) {

        DoNotTerminate.forbidExit();

        try {
            Scanner in = new Scanner(System.in);
            int n = in.nextInt();
            in.close();

            String s = Integer.toString(n);

            if (n == Integer.parseInt(s)) {
                System.out.println("Good job");
            } else {
                System.out.println("Wrong answer.");
            }

        } catch (DoNotTerminate.ExitTrappedException e) {
            System.out.println("Unsuccessful Termination!!");
        }
    }
}

class DoNotTerminate {

    public static class ExitTrappedException extends SecurityException {

        private static final long serialVersionUID = 1;
    }

    public static void forbidExit() {

        final SecurityManager securityManager = new SecurityManager() {

            @Override
            public void checkPermission(Permission permission) {

                if (permission.getName().contains("exitVM")) {
                    throw new ExitTrappedException();
                }
            }
        };

        System.setSecurityManager(securityManager);
    }
}
```

## Output

**Sample Input 0**

```text
100
```

**Sample Output 0**

```text
Good job
```

## Complexity Analysis

- **Time Complexity:** O(1) — integer-to-string conversion and parsing take constant time for the given integer range.
- **Auxiliary Space:** O(1) — only a fixed number of variables are used.

## Concepts Learned

- Integer to String conversion
- `Integer.toString()`
- String to Integer conversion
- `Integer.parseInt()`
- Java wrapper classes
- `Scanner`
- Conditional statements
- Standard output (`System.out`)
