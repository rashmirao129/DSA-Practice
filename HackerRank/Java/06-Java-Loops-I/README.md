
# Java Loops I

**Platform:** HackerRank  
**Domain:** Java – Introduction  
**Problem:** [Java Loops I](https://www.hackerrank.com/challenges/java-loops-i/problem)  
**Language:** Java 7  
**Difficulty:** Easy

---

## Problem Statement

Given an integer `N`, print its first 10 multiples.

Each multiple should be printed on a new line in the following format:

`N x i = result`

Here, `i` ranges from 1 to 10.

## Example

**Input:**

```text
2
```

**Output:**

```text
2 x 1 = 2
2 x 2 = 4
2 x 3 = 6
2 x 4 = 8
2 x 5 = 10
2 x 6 = 12
2 x 7 = 14
2 x 8 = 16
2 x 9 = 18
2 x 10 = 20
```

## Approach

The problem can be solved using a `for` loop.

1. Read the integer `N` from the input.
2. Initialize the loop variable `i` to 1.
3. Execute the loop while `i` is less than or equal to 10.
4. Calculate the multiple using `N * i`.
5. Print the result in the required format.
6. Increment `i` after each iteration.

## Java Solution

```java
import java.io.*;

public class Solution {
    public static void main(String[] args) throws IOException {

        BufferedReader bufferedReader =
            new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(bufferedReader.readLine().trim());

        for (int i = 1; i <= 10; i++) {
            System.out.println(N + " x " + i + " = " + (N * i));
        }

        bufferedReader.close();
    }
}
```

## Code Explanation

### 1. Reading Input

```java
int N = Integer.parseInt(bufferedReader.readLine().trim());
```

- `readLine()` reads the input as a String.
- `trim()` removes leading and trailing whitespace.
- `Integer.parseInt()` converts the String into an integer.
- The resulting integer is stored in `N`.

### 2. For Loop

```java
for (int i = 1; i <= 10; i++)
```

- `int i = 1`: Initializes the loop variable.
- `i <= 10`: Checks the loop condition.
- `i++`: Increments the loop variable by 1.

The loop executes 10 times, with `i` taking values from 1 to 10.

### 3. Multiplication and Output

```java
System.out.println(N + " x " + i + " = " + (N * i));
```

- `N`: The input number.
- `i`: The current loop iteration.
- `N * i`: Calculates the multiplication result.
- `+`: Joins text and values using String concatenation.
- `println()`: Prints the result and moves to the next line.

## Dry Run

For input `N = 2`:

| Iteration | i | Calculation | Result |
|---|---:|---|---:|
| 1 | 1 | 2 × 1 | 2 |
| 2 | 2 | 2 × 2 | 4 |
| 3 | 3 | 2 × 3 | 6 |
| 4 | 4 | 2 × 4 | 8 |
| 5 | 5 | 2 × 5 | 10 |
| 6 | 6 | 2 × 6 | 12 |
| 7 | 7 | 2 × 7 | 14 |
| 8 | 8 | 2 × 8 | 16 |
| 9 | 9 | 2 × 9 | 18 |
| 10 | 10 | 2 × 10 | 20 |

After the tenth iteration, `i` becomes 11. The condition `i <= 10` becomes false, and the loop terminates.

## Complexity Analysis

**Time Complexity: O(1)**

The loop executes exactly 10 times, irrespective of the input value.

**Space Complexity: O(1)**

Only a fixed amount of additional space is used for the loop variable and input value.

## Key Concepts Learned

- `for` loop
- Loop initialization, condition, and update
- Increment operator (`++`)
- Multiplication operator (`*`)
- String concatenation
- `System.out.println()`
- `BufferedReader`
- `Integer.parseInt()`

## Key Takeaway

Loops allow us to execute repetitive operations efficiently without writing the same statements multiple times.
