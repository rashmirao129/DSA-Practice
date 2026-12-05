
# List Comprehensions

**Platform:** HackerRank\
**Track:** Python\
**Category:** Basic Data Types\
**Language:** Python 3\
**Difficulty:** Easy\
**Problem:** [List Comprehensions](https://www.hackerrank.com/challenges/list-comprehensions/problem)

## Problem Overview

Given three integers `x`, `y`, and `z` representing the dimensions of a cuboid, and another integer `n`, generate all possible coordinates `[i, j, k]` on a 3D grid.

The coordinates must satisfy:

- `0 <= i <= x`
- `0 <= j <= y`
- `0 <= k <= z`

Exclude coordinates where the sum of their elements equals `n`.

The resulting list must be printed in lexicographic increasing order.

The problem specifically requires using list comprehensions instead of multiple traditional loops.

## Sample Input

```text
1
1
1
2
```

## Sample Output

```text
[[0, 0, 0], [0, 0, 1], [0, 1, 0], [1, 0, 0], [1, 1, 1]]
```

## Solution Approach

The problem can be solved using a nested list comprehension.

1. Read the four integers `x`, `y`, `z`, and `n`.
2. Use `range(x + 1)` to generate values from `0` to `x`.
3. Use `range(y + 1)` to generate values from `0` to `y`.
4. Use `range(z + 1)` to generate values from `0` to `z`.
5. Combine the three values into a coordinate list `[i, j, k]`.
6. Apply the condition `i + j + k != n` to exclude coordinates whose sum equals `n`.
7. Print the resulting list.

## Python Solution

```python
if __name__ == '__main__':
    x = int(input())
    y = int(input())
    z = int(input())
    n = int(input())

    print([[i, j, k]
           for i in range(x + 1)
           for j in range(y + 1)
           for k in range(z + 1)
           if i + j + k != n])
```

## Understanding the Important Concepts

### 1. List Comprehension

A list comprehension is a concise way to create a new list in Python.

Instead of creating an empty list and adding elements using `append()`, we can generate the elements directly.

Traditional approach:

```python
numbers = []

for i in range(5):
    numbers.append(i)

print(numbers)
```

Using list comprehension:

```python
numbers = [i for i in range(5)]

print(numbers)
```

Both approaches produce:

```text
[0, 1, 2, 3, 4]
```

### 2. Understanding range()

The `range()` function generates a sequence of integers.

```python
range(5)
```

Produces:

```text
0, 1, 2, 3, 4
```

The ending value is excluded.

In this challenge, we use:

```python
range(x + 1)
```

This generates integers from `0` through `x`, including `x`.

The same logic applies to `y` and `z`.

### 3. Nested List Comprehension

A nested list comprehension allows multiple iterations inside one list comprehension.

```python
[[i, j, k]
 for i in range(x + 1)
 for j in range(y + 1)
 for k in range(z + 1)]
```

This is equivalent to three nested `for` loops.

The first iteration generates values for `i`, the second generates values for `j`, and the third generates values for `k`.

### 4. Creating Coordinate Lists

```python
[i, j, k]
```

Combines three values into one list representing a coordinate in a 3D grid.

For example:

```python
i = 0
j = 1
k = 0
```

Produces:

```python
[0, 1, 0]
```

### 5. Conditional Filtering in List Comprehension

```python
if i + j + k != n
```

The condition filters the generated coordinates.

The `!=` operator means not equal to.

A coordinate is included only when the sum of its three values is different from `n`.

For example, when `n = 2`:

- `[0, 0, 1]` is included because its sum is `1`.
- `[0, 1, 1]` is excluded because its sum is `2`.
- `[1, 1, 1]` is included because its sum is `3`.

### 6. Lexicographic Ordering

The nested iterations naturally generate coordinates in lexicographic increasing order.

The innermost variable `k` changes first, followed by `j`, and then `i`.

No additional sorting is required.

## Dry Run

### Input

```text
1
1
1
2
```

Initial values:

- `x = 1`
- `y = 1`
- `z = 1`
- `n = 2`

| i | j | k | Sum | Action |
|---|---|---|---|---|
| 0 | 0 | 0 | 0 | Include |
| 0 | 0 | 1 | 1 | Include |
| 0 | 1 | 0 | 1 | Include |
| 0 | 1 | 1 | 2 | Exclude |
| 1 | 0 | 0 | 1 | Include |
| 1 | 0 | 1 | 2 | Exclude |
| 1 | 1 | 0 | 2 | Exclude |
| 1 | 1 | 1 | 3 | Include |

### Final Output

```text
[[0, 0, 0], [0, 0, 1], [0, 1, 0], [1, 0, 0], [1, 1, 1]]
```

## Complexity Analysis

**Time Complexity: O((x + 1) * (y + 1) * (z + 1))**

The list comprehension considers every possible coordinate in the 3D grid.

The total number of candidate coordinates is:

`(x + 1) * (y + 1) * (z + 1)`

Each coordinate requires a constant-time sum calculation and condition check.

**Space Complexity: O(V)**

Here, `V` represents the number of valid coordinates stored in the resulting list.

Each valid coordinate contains three elements, and the complete result is stored in memory.

The additional working space, excluding the output list, is O(1).

## Concepts Learned

- List comprehensions
- Nested list comprehensions
- Python `range()` function
- Conditional filtering using `if`
- Comparison operator (`!=`)
- Generating coordinates in a 3D grid
- Lexicographic ordering
- Reading input using `input()`
- Type conversion using `int()`
- Python's `__name__` variable

## Key Takeaway

List comprehensions provide a concise and readable way to create lists in Python.

They combine iteration, value generation, and conditional filtering into a single expression.

This challenge demonstrates how multiple nested iterations and conditions can be handled using one list comprehension instead of several traditional `for` loops.
