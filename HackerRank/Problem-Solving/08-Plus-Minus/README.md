
# Plus Minus

**Platform:** HackerRank  
**Track:** Problem Solving  
**Subdomain:** Algorithms - Warmup  
**Language:** Python  
**Problem:** [Plus Minus](https://www.hackerrank.com/challenges/plus-minus/problem)

## Problem Overview

The objective is to calculate the proportions of positive numbers, negative numbers, and zeros in a given array of integers.

Each proportion must be printed on a separate line with exactly six decimal places.

## Solution Approach

1. Find the total number of elements using `len(arr)`.
2. Initialize three counters for positive, negative, and zero values.
3. Iterate through the array using a `for` loop.
4. Use `if`, `elif`, and `else` to identify each number.
5. Increment the corresponding counter.
6. Divide each counter by the total number of elements.
7. Use f-string formatting with `.6f` to print six decimal places.

## Python Solution

```python
def plusMinus(arr):

    total = len(arr)

    positive_count = 0
    negative_count = 0
    zero_count = 0

    for number in arr:

        if number > 0:
            positive_count += 1

        elif number < 0:
            negative_count += 1

        else:
            zero_count += 1

    print(f"{positive_count / total:.6f}")
    print(f"{negative_count / total:.6f}")
    print(f"{zero_count / total:.6f}")


if __name__ == '__main__':
    n = int(input().strip())

    arr = list(map(int, input().rstrip().split()))

    plusMinus(arr)
```

## Sample Input

```text
6
-4 3 -9 0 4 1
```

## Sample Output

```text
0.500000
0.333333
0.166667
```

## Explanation

The array contains six elements:

- Positive numbers: 3
- Negative numbers: 2
- Zeros: 1

The proportions are:

- Positive: 3 / 6 = 0.500000
- Negative: 2 / 6 = 0.333333
- Zero: 1 / 6 = 0.166667

## Complexity Analysis

- **Time Complexity:** O(n) - Each array element is visited once.
- **Auxiliary Space:** O(1) - Only a fixed number of variables are used.

## Concepts Learned

- Python functions
- `len()`
- `for` loops
- `if`, `elif`, and `else`
- Conditional counting
- Incrementing counters
- Floating-point division
- F-string formatting
- Decimal precision
- Time and auxiliary space complexity
