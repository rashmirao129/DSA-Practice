
# Divisible Sum Pairs

**Platform:** HackerRank  
**Track:** Problem Solving  
**Category:** Arrays / Nested Loops / Mathematics  
**Difficulty:** Easy  
**Language:** Python 3  
**Problem Link:** [Divisible Sum Pairs](https://www.hackerrank.com/challenges/divisible-sum-pairs/problem)

---

## Problem Overview

Given an integer array `ar` and a positive integer `k`, find the number of pairs of indices `(i, j)` satisfying the following conditions:

- `i < j`
- `(ar[i] + ar[j]) % k == 0`

Return the total number of valid pairs.

Each pair must contain two elements from different indices, and each valid pair should be counted only once.

## Example

**Input:**

```text
6 3
1 3 2 6 1 2
```

**Output:**

```text
5
```

**Explanation:**

The five valid pairs are:

- `(1, 2)` at indices `(0, 2)` → Sum = 3
- `(1, 2)` at indices `(0, 5)` → Sum = 3
- `(3, 6)` at indices `(1, 3)` → Sum = 9
- `(2, 1)` at indices `(2, 4)` → Sum = 3
- `(1, 2)` at indices `(4, 5)` → Sum = 3

Every sum is divisible by 3.

Therefore, the answer is 5.

---

## Solution Approach

The problem is solved using nested loops and the modulo operator.

1. Initialize a counter variable `result` to zero.
2. Use an outer loop to select the first element.
3. Use an inner loop to select the second element, starting from `i + 1`.
4. Calculate the sum of the two selected elements.
5. Use the modulo operator `%` to check whether the sum is divisible by `k`.
6. If the remainder is zero, increment the counter.
7. Continue until all valid index pairs have been checked.
8. Return the final count.

Starting the inner loop at `i + 1` ensures that the same element is not paired with itself and that each pair is counted only once.

---

## Python Solution

```python
#!/bin/python3

import os

def divisibleSumPairs(n, k, ar):

    result = 0

    for i in range(n):
        for j in range(i + 1, n):

            if (ar[i] + ar[j]) % k == 0:
                result += 1

    return result


if __name__ == '__main__':
    fptr = open(os.environ['OUTPUT_PATH'], 'w')

    first_multiple_input = input().rstrip().split()

    n = int(first_multiple_input[0])
    k = int(first_multiple_input[1])

    ar = list(map(int, input().rstrip().split()))

    result = divisibleSumPairs(n, k, ar)

    fptr.write(str(result) + '\n')

    fptr.close()
```

---

## Code Explanation

### 1. Initialize the Counter

```python
result = 0
```

Stores the total number of valid pairs.

### 2. Select the First Element

```python
for i in range(n):
```

The outer loop selects the first index of a possible pair.

### 3. Select the Second Element

```python
for j in range(i + 1, n):
```

The inner loop selects the second index.

Starting from `i + 1` ensures that:

- Both indices are different.
- The condition `i < j` is maintained.
- Duplicate index pairs are not counted.

### 4. Check Divisibility

```python
if (ar[i] + ar[j]) % k == 0:
```

Adds the two selected elements and checks whether the remainder after division by `k` is zero.

### 5. Increment the Counter

```python
result += 1
```

Increases the count whenever a valid pair is found.

### 6. Return the Result

```python
return result
```

Returns the total number of valid pairs.

---

## Dry Run

**Input:**

```text
n = 6
k = 3
ar = [1, 3, 2, 6, 1, 2]
```

The algorithm checks pairs where `i < j`.

| Index Pair | Values | Sum | Sum % 3 | Valid? |
|---|---|---:|---:|---|
| (0, 1) | 1, 3 | 4 | 1 | No |
| (0, 2) | 1, 2 | 3 | 0 | Yes |
| (0, 3) | 1, 6 | 7 | 1 | No |
| (0, 4) | 1, 1 | 2 | 2 | No |
| (0, 5) | 1, 2 | 3 | 0 | Yes |
| (1, 2) | 3, 2 | 5 | 2 | No |
| (1, 3) | 3, 6 | 9 | 0 | Yes |
| (1, 4) | 3, 1 | 4 | 1 | No |
| (1, 5) | 3, 2 | 5 | 2 | No |
| (2, 3) | 2, 6 | 8 | 2 | No |
| (2, 4) | 2, 1 | 3 | 0 | Yes |
| (2, 5) | 2, 2 | 4 | 1 | No |
| (3, 4) | 6, 1 | 7 | 1 | No |
| (3, 5) | 6, 2 | 8 | 2 | No |
| (4, 5) | 1, 2 | 3 | 0 | Yes |

The valid pairs are:

```text
(0, 2)
(0, 5)
(1, 3)
(2, 4)
(4, 5)
```

**Final Output:**

```text
5
```

---

## Complexity Analysis

Let `n` represent the number of elements in the array.

- **Outer Loop:** O(n)
- **Inner Loop:** O(n) for each outer iteration.
- **Overall Time Complexity:** O(n²), because every possible pair is checked.
- **Auxiliary Space:** O(1), because only a counter and loop variables are used.

---

## Concepts Learned

- Python Lists
- Array Traversal
- Nested Loops
- `range()` Function
- Indexing
- Pair Generation
- Modulo Operator (`%`)
- Divisibility
- Conditional Statements
- Counter Variables
- Increment Assignment (`+=`)
- Function Parameters
- Return Statements
- Time and Space Complexity

---

## Key Takeaways

- Use nested loops to examine pairs of array elements.
- Start the inner loop at `i + 1` to avoid duplicate pairs.
- Use `%` to check whether a sum is divisible by the given divisor.
- Increment the counter whenever a valid pair is found.
- Return the count instead of printing it inside the function.
- The solution achieves O(n²) time complexity and O(1) auxiliary space.
