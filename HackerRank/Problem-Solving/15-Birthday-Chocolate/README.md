
# Subarray Division (The Birthday Bar)

**Platform:** HackerRank  
**Track:** Problem Solving  
**Category:** Implementation  
**Difficulty:** Easy  
**Language:** Python 3  
**Problem:** [Subarray Division](https://www.hackerrank.com/challenges/the-birthday-bar/problem)

## Problem Overview

The objective is to determine how many ways Lily can divide a chocolate bar into a contiguous segment satisfying two conditions based on Ron's birth day and birth month.

Given an integer array `s`, Ron's birth day `d`, and birth month `m`:

1. The selected segment must contain exactly `m` consecutive elements.
2. The sum of those elements must equal `d`.

Return the total number of segments that satisfy both conditions.

## Sample Input 0

```text
5
1 2 1 3 2
3 2
```

## Sample Output 0

```text
2
```

## Explanation

The given values are:

- Chocolate bar: `[1, 2, 1, 3, 2]`
- Birth day: `d = 3`
- Birth month: `m = 2`

The valid segments are:

- `[1, 2]` with a sum of 3.
- `[2, 1]` with a sum of 3.

Both segments contain exactly two consecutive elements and their sums equal Ron's birth day.

Therefore, the total number of valid segments is 2.

## Sample Input 1

```text
6
1 1 1 1 1 1
3 2
```

## Sample Output 1

```text
0
```

## Explanation

Every consecutive segment of length 2 has a sum of 2.

None of the segments has the required sum of 3.

Therefore, the result is 0.

## Sample Input 2

```text
1
4
4 1
```

## Sample Output 2

```text
1
```

## Explanation

The only available segment is `[4]`.

Its length is 1 and its sum is 4, satisfying both conditions.

Therefore, the result is 1.

## Solution Approach

The problem can be solved efficiently using the Sliding Window technique.

1. Check whether the required segment length `m` exceeds the array length. If it does, return 0.
2. Initialize a counter called `count` to zero.
3. Calculate the sum of the first `m` elements.
4. If the initial window sum equals `d`, increment the counter.
5. Use a `for` loop to slide the window through the remaining array.
6. Add the incoming element to the current window sum.
7. Subtract the outgoing element from the current window sum.
8. Check whether the updated window sum equals `d`.
9. Increment the counter whenever a valid segment is found.
10. Return the final count.

The Sliding Window technique avoids recalculating the sum of every segment from scratch.

## Python Solution

```python
#!/bin/python3

import os

def birthday(s, d, m):
    if m > len(s):
        return 0

    count = 0
    window_sum = sum(s[:m])

    if window_sum == d:
        count += 1

    for i in range(m, len(s)):
        window_sum += s[i]
        window_sum -= s[i - m]

        if window_sum == d:
            count += 1

    return count


if __name__ == '__main__':
    fptr = open(os.environ['OUTPUT_PATH'], 'w')

    n = int(input().strip())

    s = list(map(int, input().rstrip().split()))

    first_multiple_input = input().rstrip().split()

    d = int(first_multiple_input[0])
    m = int(first_multiple_input[1])

    result = birthday(s, d, m)

    fptr.write(str(result) + '\n')

    fptr.close()
```

## Code Explanation

**1. Define the Function**

```python
def birthday(s, d, m):
```

Defines a function that accepts the chocolate bar array, Ron's birth day, and birth month.

**2. Check Whether the Segment Is Possible**

```python
if m > len(s):
    return 0
```

Returns 0 if the required segment length is greater than the available number of chocolate squares.

**3. Initialize the Counter**

```python
count = 0
```

Stores the number of valid chocolate segments.

**4. Calculate the First Window Sum**

```python
window_sum = sum(s[:m])
```

Uses list slicing to select the first `m` elements and calculates their sum.

**5. Check the First Window**

```python
if window_sum == d:
    count += 1
```

Increments the counter if the first segment has the required sum.

**6. Slide the Window**

```python
for i in range(m, len(s)):
```

Iterates through the remaining array elements to move the window forward.

**7. Add the Incoming Element**

```python
window_sum += s[i]
```

Adds the next element entering the current window.

**8. Remove the Outgoing Element**

```python
window_sum -= s[i - m]
```

Subtracts the element that leaves the current window.

**9. Check the Updated Window**

```python
if window_sum == d:
    count += 1
```

If the new window sum equals Ron's birth day, increments the counter.

**10. Return the Result**

```python
return count
```

Returns the total number of valid segments.

## Dry Run

Sample Input:

```text
5
1 2 1 3 2
3 2
```

Initial values:

- `s = [1, 2, 1, 3, 2]`
- `d = 3`
- `m = 2`

First window:

`[1, 2]`

Sum:

`1 + 2 = 3`

Count = 1

The window then moves through the remaining elements.

| Step | Incoming Element | Outgoing Element | Current Window | Sum | Count |
|---|---:|---:|---|---:|---:|
| Initial | — | — | `[1, 2]` | 3 | 1 |
| 1 | 1 | 1 | `[2, 1]` | 3 | 2 |
| 2 | 3 | 2 | `[1, 3]` | 4 | 2 |
| 3 | 2 | 1 | `[3, 2]` | 5 | 2 |

Final Output:

```text
2
```

## Complexity Analysis

- **Time Complexity:** O(n) — the first window is calculated once, and each remaining element is processed once.
- **Auxiliary Space:** O(1) — only a constant number of variables are used.

## Concepts Learned

- Python lists
- Array traversal
- List slicing (`s[:m]`)
- `sum()` function
- Sliding Window technique
- Contiguous subarrays
- `for` loops
- Conditional statements
- Arithmetic operations
- Counter variables (`+= 1`)
- Time and space complexity

## Key Takeaways

- A contiguous segment contains consecutive elements of an array.
- The segment length must equal Ron's birth month.
- The segment sum must equal Ron's birth day.
- Sliding Window reuses the previous sum instead of recalculating every segment.
- Adding the incoming element and subtracting the outgoing element moves the window forward.
- The solution takes O(n) time and O(1) auxiliary space.
