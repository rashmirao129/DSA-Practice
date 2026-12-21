
# Staircase

**Platform:** HackerRank  
**Track:** Problem Solving  
**Subdomain:** Algorithms - Warmup  
**Language:** Python  
**Problem:** [Staircase](https://www.hackerrank.com/challenges/staircase/problem)

## Problem Overview

The objective is to print a right-aligned staircase of size n using spaces and hash (`#`) symbols.

The staircase must have equal height and width, both equal to n.

Each row contains one additional hash symbol compared to the previous row. The last row must not contain any leading spaces.

## Solution Approach

1. Read the integer n representing the staircase size.
2. Use a `for` loop to iterate from 1 to n.
3. Calculate the number of leading spaces using `n - i`.
4. Generate the hash symbols using the current row number `i`.
5. Join the spaces and hash symbols.
6. Print each row to form the right-aligned staircase.

## Python Solution

```python
def staircase(n):

    for i in range(1, n + 1):

        spaces = " " * (n - i)
        hashes = "#" * i

        print(spaces + hashes)


if __name__ == '__main__':
    n = int(input().strip())

    staircase(n)
```

## Sample Input

```text
6
```

## Sample Output

```text
     #
    ##
   ###
  ####
 #####
######
```

## Explanation

For a staircase of size 6:

- The first row contains 5 spaces and 1 hash.
- The second row contains 4 spaces and 2 hashes.
- The third row contains 3 spaces and 3 hashes.
- The fourth row contains 2 spaces and 4 hashes.
- The fifth row contains 1 space and 5 hashes.
- The sixth row contains 0 spaces and 6 hashes.

The staircase is right-aligned, and its height and width are both 6.

## Complexity Analysis

- **Time Complexity:** O(n²) - The program prints n rows, each containing n characters.
- **Auxiliary Space:** O(n) - Temporary strings of up to n characters are created.

## Concepts Learned

- Python functions
- `for` loops
- `range()`
- String multiplication
- String concatenation
- Conditional pattern construction
- Printing formatted output
- Time and auxiliary space complexity
