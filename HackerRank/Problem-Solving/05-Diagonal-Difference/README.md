
# Diagonal Difference

**Platform:** HackerRank\
**Track:** Problem Solving\
**Category:** Algorithms - Warmup\
**Language:** Python 3\
**Difficulty:** Easy\
**Problem:** [Diagonal Difference](https://www.hackerrank.com/challenges/diagonal-difference/problem)

## Problem Overview

Given a square matrix, calculate the absolute difference between the sums of its two diagonals.

The two diagonals are:

1. Primary Diagonal: Runs from the top-left corner to the bottom-right corner.
2. Secondary Diagonal: Runs from the top-right corner to the bottom-left corner.

The function must return the absolute difference between these two diagonal sums.

## Sample Input

```text
3
11 2 4
4 5 6
10 8 -12
```

## Sample Output

```text
15
```

## Explanation

The given matrix is:

```text
11   2   4
 4   5   6
10   8 -12
```

**Primary Diagonal:**

```text
11
   5
     -12
```

Sum = 11 + 5 + (-12) = 4

**Secondary Diagonal:**

```text
     4
   5
10
```

Sum = 4 + 5 + 10 = 19

The absolute difference between the two sums is 15.

## Solution Approach

The problem can be solved using a single `for` loop.

1. Find the matrix size using `len(arr)`.
2. Initialize two variables, `primary_sum` and `secondary_sum`, to zero.
3. Iterate through the matrix using `range(n)`.
4. Access the primary diagonal using `arr[i][i]`.
5. Access the secondary diagonal using `arr[i][n - 1 - i]`.
6. Add the corresponding elements to their respective sums.
7. Return the absolute difference using Python's built-in `abs()` function.

## Python Solution

```python
def diagonalDifference(arr):
    n = len(arr)

    primary_sum = 0
    secondary_sum = 0

    for i in range(n):
        primary_sum += arr[i][i]
        secondary_sum += arr[i][n - 1 - i]

    return abs(primary_sum - secondary_sum)
```

## Understanding the Important Concepts

### 1. Two-Dimensional Lists

A two-dimensional list is a list containing other lists.

For example:

```python
arr = [
    [11, 2, 4],
    [4, 5, 6],
    [10, 8, -12]
]
```

Each inner list represents one row of the matrix.

We can access an element using its row and column indexes:

```python
arr[row][column]
```

For example:

```python
arr[0][0]  # 11
arr[1][1]  # 5
arr[2][2]  # -12
```

### 2. Primary Diagonal

The primary diagonal runs from the top-left corner to the bottom-right corner.

Its row and column indexes are the same.

```python
arr[i][i]
```

For a 3 × 3 matrix, the elements are:

- `arr[0][0]` = 11
- `arr[1][1]` = 5
- `arr[2][2]` = -12

The sum is:

```python
primary_sum = 11 + 5 + (-12)
```

Result:

```python
primary_sum = 4
```

### 3. Secondary Diagonal

The secondary diagonal runs from the top-right corner to the bottom-left corner.

Its row index increases while its column index decreases.

```python
arr[i][n - 1 - i]
```

For a 3 × 3 matrix:

- `arr[0][2]` = 4
- `arr[1][1]` = 5
- `arr[2][0]` = 10

The sum is:

```python
secondary_sum = 4 + 5 + 10
```

Result:

```python
secondary_sum = 19
```

### 4. Understanding Zero-Based Indexing

Python uses zero-based indexing.

This means the first element has index `0`, not `1`.

For a 3 × 3 matrix, the indexes are:

| | Column 0 | Column 1 | Column 2 |
|---|---|---|---|
| Row 0 | arr[0][0] | arr[0][1] | arr[0][2] |
| Row 1 | arr[1][0] | arr[1][1] | arr[1][2] |
| Row 2 | arr[2][0] | arr[2][1] | arr[2][2] |

Understanding these indexes is essential for accessing diagonal elements correctly.

### 5. Understanding the Secondary Diagonal Index

```python
arr[i][n - 1 - i]
```

The expression `n - 1` gives the last valid column index.

For a matrix of size 3:

```python
n - 1 = 2
```

As the row index increases, the column index decreases.

| i | n - 1 - i | Element |
|---|---|---|
| 0 | 2 | arr[0][2] |
| 1 | 1 | arr[1][1] |
| 2 | 0 | arr[2][0] |

This allows us to access the secondary diagonal using the same loop as the primary diagonal.

### 6. Compound Assignment Operator (+=)

```python
primary_sum += arr[i][i]
```

The `+=` operator adds a value to an existing variable and stores the updated result.

It is equivalent to:

```python
primary_sum = primary_sum + arr[i][i]
```

We use this operator to accumulate the diagonal elements.

The same logic applies to `secondary_sum`.

### 7. Absolute Value Function

```python
return abs(primary_sum - secondary_sum)
```

Python's built-in `abs()` function returns the non-negative magnitude of a number.

For example:

```python
abs(4 - 19)
```

Returns:

```text
15
```

This ensures that the difference is never negative, regardless of which diagonal has the larger sum.

### 8. The len() Function

```python
n = len(arr)
```

The `len()` function returns the number of elements in a list.

Here, it returns the number of rows in the matrix.

Since the matrix is square, the number of rows is also equal to the number of columns.

## Dry Run

### Sample Input

```text
3
11 2 4
4 5 6
10 8 -12
```

Initial values:

- `n = 3`
- `primary_sum = 0`
- `secondary_sum = 0`

| Iteration | i | Primary element | Secondary element | Primary sum | Secondary sum |
|---|---:|---|---|---:|---:|
| 1 | 0 | arr[0][0] = 11 | arr[0][2] = 4 | 11 | 4 |
| 2 | 1 | arr[1][1] = 5 | arr[1][1] = 5 | 16 | 9 |
| 3 | 2 | arr[2][2] = -12 | arr[2][0] = 10 | 4 | 19 |

After the loop:

```python
primary_sum = 4
secondary_sum = 19
```

The function returns the absolute difference.

### Final Output

```text
15
```

## Complexity Analysis

**Time Complexity: O(n)**

The loop iterates through the matrix exactly `n` times.

In every iteration, it accesses two diagonal elements and updates two sum variables.

Therefore, the time complexity is O(n).

**Auxiliary Space Complexity: O(1)**

The solution uses only a fixed number of variables to calculate the diagonal sums.

It does not create any additional data structures.

The input matrix itself requires O(n²) space, but it is provided as input and is not counted as auxiliary space.

## Concepts Learned

- Two-dimensional lists
- Square matrices
- Zero-based indexing
- Primary and secondary diagonals
- Matrix element access
- Python `for` loops
- `range()` function
- `len()` function
- Compound assignment operator (`+=`)
- Absolute value using `abs()`
- Functions and return statements
- Time and auxiliary space complexity

## Key Takeaway

A square matrix contains two diagonals that can be accessed using different index patterns.

The primary diagonal uses the same row and column index, while the secondary diagonal uses a decreasing column index.

By calculating both sums in a single loop and using Python's `abs()` function, we can efficiently find the absolute difference between the diagonal sums.
