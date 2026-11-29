
# Python: Loops

**Platform:** HackerRank  
**Problem Link:** [Loops](https://www.hackerrank.com/challenges/python-loops/problem)  
**Domain:** Python – Introduction  
**Difficulty:** Easy  
**Language:** Python 3

---

## Problem Description

Given an integer `n`, print the square of every non-negative integer that is less than `n`.

The numbers considered are:

`0, 1, 2, ..., n - 1`

Each squared result must be printed on a separate line.

## Example

**Input:**

```text
5
```

**Output:**

```text
0
1
4
9
16
```

**Explanation:**

The non-negative integers less than 5 are:

`0, 1, 2, 3, 4`

Calculate the square of each number:

- 0² = 0
- 1² = 1
- 2² = 4
- 3² = 9
- 4² = 16

Each result is printed on a separate line.

## Approach: Using a For Loop and range()

The problem can be solved using Python's `for` loop and `range()` function.

### Step 1: Read the Input

```python
n = int(input())
```

- `input()` reads the value from standard input.
- `int()` converts the input string into an integer.
- The integer is stored in the variable `n`.

### Step 2: Generate the Numbers

```python
for i in range(n):
```

The `range(n)` function generates integers starting from 0 and ending at `n - 1`.

For example:

```python
range(5)
```

Generates:

`0, 1, 2, 3, 4`

The ending value is excluded.

### Step 3: Calculate and Print the Square

```python
print(i ** 2)
```

- `i` represents the current number.
- `**` is the exponentiation operator.
- `2` represents the power.
- `print()` displays the calculated square on a separate line.

For example:

`3 ** 2 = 9`

## Python Solution

```python
if __name__ == '__main__':
    n = int(input())

    for i in range(n):
        print(i ** 2)
```

## Code Explanation

### 1. Main Execution Block

```python
if __name__ == '__main__':
```

Checks whether the Python file is being executed directly.

This is a commonly used structure in Python programs.

### 2. Read the Input

```python
n = int(input())
```

Reads the input, converts it into an integer, and stores it in `n`.

### 3. For Loop

```python
for i in range(n):
```

The loop iterates through all non-negative integers smaller than `n`.

The loop variable `i` starts at 0 and increases by 1 during every iteration.

### 4. Exponentiation Operator

```python
print(i ** 2)
```

The `**` operator performs exponentiation.

It calculates the square of the current number.

Examples:

| Expression | Calculation | Result |
|---|---|---:|
| `0 ** 2` | 0 × 0 | 0 |
| `1 ** 2` | 1 × 1 | 1 |
| `2 ** 2` | 2 × 2 | 4 |
| `3 ** 2` | 3 × 3 | 9 |
| `4 ** 2` | 4 × 4 | 16 |

## Understanding Python range()

The general syntax is:

```python
range(start, stop, step)
```

| Parameter | Meaning |
|---|---|
| `start` | Starting value; defaults to 0 |
| `stop` | Ending boundary; excluded |
| `step` | Difference between consecutive values; defaults to 1 |

In this problem:

```python
range(n)
```

is equivalent to:

```python
range(0, n, 1)
```

For example:

```python
range(5)
```

Generates:

`0, 1, 2, 3, 4`

## Dry Run

**Input:**

```text
5
```

Initial variable:

```python
n = 5
```

The loop executes:

```python
for i in range(5):
    print(i ** 2)
```

| Iteration | i | Calculation | Output |
|---:|---:|---|---:|
| 1 | 0 | 0 ** 2 | 0 |
| 2 | 1 | 1 ** 2 | 1 |
| 3 | 2 | 2 ** 2 | 4 |
| 4 | 3 | 3 ** 2 | 9 |
| 5 | 4 | 4 ** 2 | 16 |

After the fifth iteration, there are no more values in `range(5)`, so the loop terminates.

**Final Output:**

```text
0
1
4
9
16
```

## Complexity Analysis

**Time Complexity: O(n)**

The loop executes `n` times, and each iteration performs a constant-time calculation and print operation.

**Auxiliary Space Complexity: O(1)**

Only a fixed number of variables are used. No additional collection is created to store the generated numbers.

## Edge Cases

- `n = 1`: Only the square of 0 is printed.
- Small positive values of `n`.
- The loop must exclude `n` itself.
- The loop must begin with 0.

## Key Concepts Learned

- Python `for` loop
- `range()` function
- Range start, stop, and step
- Exponentiation operator (`**`)
- Squaring numbers
- Input using `input()`
- Integer conversion using `int()`
- Output using `print()`
- Iteration
- Loop termination

## Key Takeaway

The `for` loop allows us to execute repetitive operations efficiently.

The `range()` function generates the required sequence of integers, while the exponentiation operator (`**`) calculates the square of each number.

By combining these concepts, we can solve the problem with a simple and efficient Python program.
