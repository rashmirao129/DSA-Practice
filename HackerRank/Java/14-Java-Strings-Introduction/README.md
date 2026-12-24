
# Java Strings Introduction

**Platform:** HackerRank  
**Track:** Java  
**Category:** Strings  
**Difficulty:** Easy  
**Language:** Java  
**Problem:** [Java Strings Introduction](https://www.hackerrank.com/challenges/java-strings-introduction/problem)

## Problem Overview

The objective is to practice working with Java Strings by performing three operations on two given strings.

Given two lowercase English strings, `A` and `B`:

1. Calculate and print the sum of their lengths.
2. Determine whether `A` is lexicographically greater than `B`.
3. Capitalize the first letter of both strings and print them on a single line, separated by a space.

## Sample Input

```text id="c5bdk9"
hello
java
```

## Sample Output

```text id="x1v3oa"
9
No
Hello Java
```

## Explanation

The given strings are:

- `A = "hello"`
- `B = "java"`

**1. Sum of String Lengths**

- Length of `"hello"` = 5
- Length of `"java"` = 4

Total = 5 + 4 = 9

**2. Lexicographical Comparison**

The string `"hello"` comes before `"java"` in dictionary order.

Therefore, `A` is not lexicographically greater than `B`.

Result: `No`

**3. Capitalize the First Letters**

- `"hello"` becomes `"Hello"`.
- `"java"` becomes `"Java"`.

Result: `Hello Java`

## Solution Approach

1. Read the two strings using the `Scanner` class.
2. Use the `length()` method to calculate the sum of their character counts.
3. Use the `compareTo()` method to compare the strings lexicographically.
4. Print `Yes` if the comparison result is positive; otherwise, print `No`.
5. Use `substring(0, 1)` to extract the first character of each string.
6. Use `toUpperCase()` to convert the first character into uppercase.
7. Use `substring(1)` to retrieve the remaining characters.
8. Join the capitalized first characters with their remaining strings using concatenation.
9. Print both capitalized strings separated by a space.

## Java Solution

```java id="v7x2q4"
import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String A = sc.next();
        String B = sc.next();

        // 1. Sum of string lengths
        System.out.println(A.length() + B.length());

        // 2. Lexicographical comparison
        System.out.println(A.compareTo(B) > 0 ? "Yes" : "No");

        // 3. Capitalize the first letter of both strings
        String capitalizedA =
            A.substring(0, 1).toUpperCase() + A.substring(1);

        String capitalizedB =
            B.substring(0, 1).toUpperCase() + B.substring(1);

        System.out.println(capitalizedA + " " + capitalizedB);

        sc.close();
    }
}
```

## Code Explanation

**1. Import the Required Packages**

```java id="8o6h5a"
import java.io.*;
import java.util.*;
```

Imports the required Java input/output and utility classes.

The `java.util` package provides the Scanner class.

**2. Read the Two Strings**

```java id="k8dm0q"
Scanner sc = new Scanner(System.in);

String A = sc.next();
String B = sc.next();
```

Creates a Scanner object and reads two strings from standard input.

**3. Calculate the Sum of String Lengths**

```java id="y0s2aa"
System.out.println(A.length() + B.length());
```

The `length()` method returns the number of characters in each string.

Both lengths are added and printed.

**4. Compare the Strings Lexicographically**

```java id="zz8q7d"
System.out.println(A.compareTo(B) > 0 ? "Yes" : "No");
```

The `compareTo()` method compares two strings lexicographically.

- A negative result means the first string is smaller.
- Zero means both strings are equal.
- A positive result means the first string is greater.

The ternary operator prints `Yes` when the comparison result is positive and `No` otherwise.

**5. Capitalize the First String**

```java id="z12jk8"
String capitalizedA =
    A.substring(0, 1).toUpperCase() + A.substring(1);
```

- `substring(0, 1)` extracts the first character.
- `toUpperCase()` converts it into uppercase.
- `substring(1)` retrieves the remaining characters.
- The `+` operator joins both parts.

**6. Capitalize the Second String**

```java id="23zgrf"
String capitalizedB =
    B.substring(0, 1).toUpperCase() + B.substring(1);
```

Performs the same capitalization operation on the second string.

**7. Print Both Capitalized Strings**

```java id="6o6pwa"
System.out.println(capitalizedA + " " + capitalizedB);
```

Joins both capitalized strings with a space and prints the result.

## Dry Run

Input:

```text id="2qz9mf"
hello
java
```

Initial values:

- `A = "hello"`
- `B = "java"`

| Operation | Calculation | Result |
|---|---|---|
| String length | 5 + 4 | 9 |
| Lexicographical comparison | `"hello".compareTo("java")` | Negative |
| Capitalize A | `Hello` | Hello |
| Capitalize B | `Java` | Java |

Final Output:

```text id="l5r1up"
9
No
Hello Java
```

## Complexity Analysis

- **Time Complexity:** O(n + m) — string comparison and capitalization process the characters of both strings.
- **Auxiliary Space:** O(n + m) — the capitalized strings require additional storage.

Here, `n` and `m` represent the lengths of strings `A` and `B`.

## Concepts Learned

- Java String class
- String declaration
- `Scanner` class
- `length()` method
- `compareTo()` method
- Lexicographical comparison
- `substring()` method
- `toUpperCase()` method
- String concatenation
- Ternary conditional operator
- String immutability
- Time and space complexity

## Key Takeaways

- Strings are sequences of characters.
- `length()` returns the total number of characters in a string.
- `compareTo()` compares strings lexicographically.
- A positive `compareTo()` result means the first string is greater.
- `substring()` extracts a portion of a string.
- `toUpperCase()` converts lowercase letters into uppercase.
- String concatenation joins multiple strings using the `+` operator.
- Java strings are immutable, so these operations create new strings rather than modifying the original strings.
