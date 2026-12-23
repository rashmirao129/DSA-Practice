
# Arithmetic Operators

**Platform:** HackerRank  
**Track:** Python  
**Category:** Introduction  
**Language:** Python 3  
**Problem:** [Arithmetic Operators](https://www.hackerrank.com/challenges/python-arithmetic-operators/problem)

## Problem Overview

The objective is to perform three basic arithmetic operations on two integers.

Given two integers `a` and `b`, print:

1. Their sum (`a + b`).
2. Their difference (`a - b`).
3. Their product (`a * b`).

Each result must be printed on a separate line.

## Sample Input

```text
3
2
```

## Sample Output

```text
5
1
6
```

## Explanation

Given:

- `a = 3`
- `b = 2`

The operations are:

- Addition: `3 + 2 = 5`
- Subtraction: `3 - 2 = 1`
- Multiplication: `3 * 2 = 6`

## Solution Approach

1. Read the first integer using `input()` and convert it using `int()`.
2. Read the second integer in the same way.
3. Use the `+` operator to calculate the sum.
4. Use the `-` operator to calculate the difference.
5. Use the `*` operator to calculate the product.
6. Print each result on a separate line.

## Python Solution

```python
if __name__ == '__main__':
    a = int(input())
    b = int(input())

    print(a + b)
    print(a - b)
    print(a * b)
```

## Code Explanation

**1. Read the First Integer**

```python
a = int(input())
```

Reads the first input value, converts it into an integer, and stores it in `a`.

**2. Read the Second Integer**

```python
b = int(input())
```

Reads the second input value, converts it into an integer, and stores it in `b`.

**3. Addition**

```python
print(a + b)
```

Uses the addition operator (`+`) to calculate the sum.

**4. Subtraction**

```python
print(a - b)
```

Uses the subtraction operator (`-`) to calculate the difference.

**5. Multiplication**

```python
print(a * b)
```

Uses the multiplication operator (`*`) to calculate the product.

## Dry Run

Input:

```text
3
2
```

| Operation | Calculation | Result |
|---|---|---:|
| Addition | 3 + 2 | 5 |
| Subtraction | 3 - 2 | 1 |
| Multiplication | 3 × 2 | 6 |

Final Output:

```text
5
1
6
```

## Complexity Analysis

- **Time Complexity:** O(1) — a fixed number of arithmetic operations are performed.
- **Auxiliary Space:** O(1) — only two variables are used to store the input values.

## Concepts Learned

- `input()` function
- Integer conversion using `int()`
- Variables and assignment
- Addition (`+`)
- Subtraction (`-`)
- Multiplication (`*`)
- `print()` function
- Main execution block (`if __name__ == '__main__':`)

## Key Takeaways

- Python uses arithmetic operators to perform mathematical calculations.
- The `+` operator performs addition.
- The `-` operator performs subtraction.
- The `*` operator performs multiplication.
- `int()` converts input strings into integers.
- Multiple `print()` statements display results on separate lines.
