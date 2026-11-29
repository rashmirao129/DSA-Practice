
# Python: Division

**Platform:** HackerRank  
**Problem Link:** [Python: Division](https://www.hackerrank.com/challenges/python-division/problem)  
**Domain:** Python – Introduction  
**Difficulty:** Easy  
**Language:** Python 3

---

## Problem Description

Given two integers `a` and `b`, perform the following operations:

1. Print the result of integer division (`a // b`).
2. Print the result of float division (`a / b`).

Print each result on a separate line.

No rounding or additional formatting is required.

## Example

**Input:**

```text
4
3
```

**Output:**

```text
1
1.3333333333333333
```

**Explanation:**

Integer Division:

`4 // 3 = 1`

Float Division:

`4 / 3 = 1.3333333333333333`

The first operation performs floor division, while the second performs true division.

## Approach

The problem can be solved using Python's two division operators.

### Step 1: Read the Input

```python
a = int(input())
b = int(input())
```

- `input()` reads a value from standard input.
- `int()` converts the input string into an integer.
- The values are stored in variables `a` and `b`.

### Step 2: Perform Integer Division

```python
print(a // b)
```

The `//` operator performs floor division.

It divides two numbers and returns the greatest integer less than or equal to the quotient.

Example:

`10 // 4 = 2`

### Step 3: Perform Float Division

```python
print(a / b)
```

The `/` operator performs true division.

It returns the division result as a floating-point number.

Example:

`10 / 4 = 2.5`

## Java Solution

Not applicable. This challenge is solved using Python.

## Python Solution

```python
if __name__ == '__main__':
    a = int(input())
    b = int(input())

    print(a // b)
    print(a / b)
```

## Code Explanation

### 1. Main Execution Block

```python
if __name__ == '__main__':
```

Checks whether the Python file is being executed directly.

This is a commonly used structure in Python programs.

### 2. Read the First Integer

```python
a = int(input())
```

Reads the first input value, converts it into an integer, and stores it in `a`.

### 3. Read the Second Integer

```python
b = int(input())
```

Reads the second input value, converts it into an integer, and stores it in `b`.

### 4. Integer Division

```python
print(a // b)
```

Uses the floor division operator to calculate the integer result.

### 5. Float Division

```python
print(a / b)
```

Uses the true division operator to calculate the floating-point result.

## Difference Between Integer Division and Float Division

| Operator | Name | Purpose | Example |
|---|---|---|---|
| `//` | Floor Division | Returns the floor of the quotient | `10 // 4 = 2` |
| `/` | True Division | Returns the division result as a float | `10 / 4 = 2.5` |

**Important:** Python's floor division rounds down toward negative infinity, not simply toward zero.

For example:

```python
print(-7 // 2)
```

Output:

```text
-4
```

## Dry Run

**Input:**

```text
4
3
```

Initial variable values:

```python
a = 4
b = 3
```

### Operation 1: Integer Division

```python
print(a // b)
```

Calculation:

```text
4 // 3 = 1
```

Output:

```text
1
```

### Operation 2: Float Division

```python
print(a / b)
```

Calculation:

```text
4 / 3 = 1.3333333333333333
```

Output:

```text
1.3333333333333333
```

### Final Output

```text
1
1.3333333333333333
```

## Complexity Analysis

**Time Complexity: O(1)**

Only two division operations are performed, each requiring constant time for the given integer inputs.

**Auxiliary Space Complexity: O(1)**

Only two integer variables are used to store the input values.

## Key Concepts Learned

- Python input using `input()`
- Integer conversion using `int()`
- Output using `print()`
- Integer division (`//`)
- Float or true division (`/`)
- Floor division
- Floating-point numbers
- Main execution block (`if __name__ == '__main__'`)

## Key Takeaway

Python provides two different division operators.

The `//` operator performs floor division, whereas the `/` operator performs true division and returns a floating-point result.

Understanding the difference between these operators is important when working with mathematical calculations in Python.
