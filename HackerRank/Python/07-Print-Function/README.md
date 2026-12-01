# Print Function

**Platform:** HackerRank  
**Track:** Python  
**Category:** Introduction  
**Problem:** [Print Function](https://www.hackerrank.com/challenges/python-print/problem)  
**Language:** Python  
**Difficulty:** Easy

## Problem Overview

Given an integer `n`, print all integers from `1` through `n` consecutively, without spaces or line breaks between them.

The solution must not use any string methods.

## Example

**Input:**

```text
3
```

**Output:**

```text
123
```

## Solution Approach

The problem can be solved using a `for` loop and Python's built-in `print()` function.

1. Read the integer `n` using `input()`.
2. Convert the input into an integer using `int()`.
3. Use `range(1, n + 1)` to generate numbers from `1` through `n`.
4. Print each number using `print(i, end='')`.
5. The `end=''` parameter prevents spaces and newlines between numbers.

## Python Solution

```python
if __name__ == '__main__':
    n = int(input())

    for i in range(1, n + 1):
        print(i, end='')
```

## Code Explanation

### 1. Reading Input

```python
n = int(input())
```

- `input()` reads the user's input as a string.
- `int()` converts it into an integer.
- The integer is stored in `n`.

### 2. Generating Consecutive Numbers

```python
for i in range(1, n + 1):
```

- `range(1, n + 1)` generates numbers starting from `1`.
- The ending value is excluded by Python.
- Therefore, `n + 1` ensures that `n` is included.

### 3. Printing Without Spaces

```python
print(i, end='')
```

- `print()` displays the current number.
- `end=''` prevents the default newline character.
- No spaces or additional characters are inserted between the numbers.

## Complexity Analysis

**Time Complexity: O(n)**

The loop executes exactly `n` times.

**Auxiliary Space Complexity: O(1)**

Only a fixed amount of additional space is used.

## Key Concepts Learned

- Python `input()`
- Type conversion using `int()`
- `for` loops
- `range()` function
- `print()` function
- `end` parameter
- Printing consecutive numbers without spaces or newlines

## Key Takeaway

The `end` parameter in Python's `print()` function controls what is printed after each value. Using `end=''` allows multiple values to be printed consecutively on the same line without spaces.
