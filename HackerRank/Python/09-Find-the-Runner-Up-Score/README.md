
# Find the Runner-Up Score!

**Platform:** HackerRank  
**Track:** Python  
**Category:** Basic Data Types  
**Problem:** [Find the Runner-Up Score!](https://www.hackerrank.com/challenges/find-second-maximum-number-in-a-list/problem)

## Problem Overview

The objective is to find the second-highest distinct score from a list of participant scores.

Duplicate scores should be considered only once when identifying the runner-up.

## Input Format

- The first line contains the number of participants (n).
- The second line contains n space-separated integers representing their scores.

## Solution Approach

1. Read the number of participants using `input()` and convert it into an integer using `int()`.
2. Read the scores using `input().split()`.
3. Use `map(int, ...)` to convert the input values into integers.
4. Use `list()` to store the scores in a Python list.
5. Use `set()` to remove duplicate scores.
6. Use `sorted()` to arrange the unique scores in ascending order.
7. Access the second-highest score using `[-2]`.
8. Print the runner-up score.

## Python Solution

```python
if __name__ == '__main__':
    n = int(input())
    arr = list(map(int, input().split()))

    unique_scores = sorted(set(arr))

    print(unique_scores[-2])
```

## Sample Input

```text
5
2 3 6 6 5
```

## Sample Output

```text
5
```

## Explanation

The given scores are `[2, 3, 6, 6, 5]`.

- Highest score: 6
- Remove duplicate scores: `[2, 3, 5, 6]`
- Second-highest distinct score: 5

Therefore, the runner-up score is `5`.

## Complexity Analysis

- **Time Complexity:** O(n log n) — removing duplicates and sorting the scores.
- **Auxiliary Space:** O(n) — storing the scores and unique values.

## Concepts Learned

- `input()`
- `int()`
- `split()`
- `map()`
- `list()`
- `set()`
- `sorted()`
- Negative indexing
- Python lists
- Removing duplicate elements
- Finding the second-highest distinct value

## Key Takeaways

- A Python list stores multiple values in a single variable.
- `set()` removes duplicate elements.
- `sorted()` arranges values in ascending order by default.
- Negative indexing accesses elements from the end of a list.
- The index `[-2]` retrieves the second-highest value from an ascending sorted list.
