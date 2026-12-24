
# Breaking the Records

**Platform:** HackerRank  
**Track:** Problem Solving  
**Category:** Implementation  
**Difficulty:** Easy  
**Language:** Python 3  
**Problem:** [Breaking the Records](https://www.hackerrank.com/challenges/breaking-best-and-worst-records/problem)

## Problem Overview

The objective is to determine how many times Maria breaks her highest and lowest scoring records during a basketball season.

The first game's score establishes both the initial maximum and minimum records.

For every subsequent game:

- If the score is greater than the highest recorded score, update the maximum record.
- If the score is lower than the lowest recorded score, update the minimum record.
- If the score equals either record, no new record is counted.

Return two integers:

1. Number of times the maximum record is broken.
2. Number of times the minimum record is broken.

## Sample Input 0

```text
9
10 5 20 20 4 5 2 25 1
```

## Sample Output 0

```text
2 4
```

## Explanation

The scores are:

`[10, 5, 20, 20, 4, 5, 2, 25, 1]`

The first score, 10, establishes both records.

**Maximum record breaks:**

- 20 breaks the previous maximum of 10.
- 25 breaks the previous maximum of 20.

Total maximum record breaks: 2.

**Minimum record breaks:**

- 5 breaks the previous minimum of 10.
- 4 breaks the previous minimum of 5.
- 2 breaks the previous minimum of 4.
- 1 breaks the previous minimum of 2.

Total minimum record breaks: 4.

Therefore, the result is:

`[2, 4]`

## Sample Input 1

```text
10
3 4 21 36 10 28 35 5 24 42
```

## Sample Output 1

```text
4 0
```

## Solution Approach

1. Initialize the maximum and minimum records using the first score.
2. Initialize two counters, `max_count` and `min_count`, to zero.
3. Use a `for` loop to iterate through the remaining scores.
4. Compare each score with the current maximum record.
5. If the score is greater, update the maximum record and increment `max_count`.
6. Otherwise, compare the score with the current minimum record.
7. If the score is smaller, update the minimum record and increment `min_count`.
8. Return both counters in a list, with the maximum count first and the minimum count second.

## Python Solution

```python
#!/bin/python3

import os

def breakingRecords(scores):

    max_score = scores[0]
    min_score = scores[0]

    max_count = 0
    min_count = 0

    for score in scores[1:]:

        if score > max_score:
            max_score = score
            max_count += 1

        elif score < min_score:
            min_score = score
            min_count += 1

    return [max_count, min_count]


if __name__ == '__main__':
    fptr = open(os.environ['OUTPUT_PATH'], 'w')

    n = int(input().strip())

    scores = list(map(int, input().rstrip().split()))

    result = breakingRecords(scores)

    fptr.write(' '.join(map(str, result)))
    fptr.write('\n')

    fptr.close()
```

## Code Explanation

**1. Define the Function**

```python
def breakingRecords(scores):
```

Defines a function that accepts a list of scores and returns the number of maximum and minimum record breaks.

**2. Initialize the Maximum Record**

```python
max_score = scores[0]
```

Stores the first game's score as the initial highest record.

**3. Initialize the Minimum Record**

```python
min_score = scores[0]
```

Stores the first game's score as the initial lowest record.

**4. Initialize the Counters**

```python
max_count = 0
min_count = 0
```

Creates separate counters for maximum and minimum record breaks.

**5. Iterate Through the Remaining Scores**

```python
for score in scores[1:]:
```

Uses a `for` loop to visit all scores after the first game.

The slice `scores[1:]` excludes the first element because it has already established the initial records.

**6. Check the Maximum Record**

```python
if score > max_score:
    max_score = score
    max_count += 1
```

If the current score is greater than the existing maximum, update the maximum record and increment its counter.

**7. Check the Minimum Record**

```python
elif score < min_score:
    min_score = score
    min_count += 1
```

If the current score is smaller than the existing minimum, update the minimum record and increment its counter.

**8. Return Both Counters**

```python
return [max_count, min_count]
```

Returns the maximum record count first and minimum record count second.

## Dry Run

Input:

```text
9
10 5 20 20 4 5 2 25 1
```

Initial values:

- `max_score = 10`
- `min_score = 10`
- `max_count = 0`
- `min_count = 0`

| Current Score | Action | Maximum Record | Minimum Record | Max Count | Min Count |
|---:|---|---:|---:|---:|---:|
| 5 | Break minimum | 10 | 5 | 0 | 1 |
| 20 | Break maximum | 20 | 5 | 1 | 1 |
| 20 | No change | 20 | 5 | 1 | 1 |
| 4 | Break minimum | 20 | 4 | 1 | 2 |
| 5 | No change | 20 | 4 | 1 | 2 |
| 2 | Break minimum | 20 | 2 | 1 | 3 |
| 25 | Break maximum | 25 | 2 | 2 | 3 |
| 1 | Break minimum | 25 | 1 | 2 | 4 |

Final Output:

```text
2 4
```

## Complexity Analysis

- **Time Complexity:** O(n) — every score is visited exactly once.
- **Auxiliary Space:** O(1) — only a constant number of variables are used to track the records and counters.

## Concepts Learned

- Python functions
- Lists and arrays
- List indexing
- List slicing (`scores[1:]`)
- `for` loops
- Conditional statements (`if`, `elif`)
- Comparison operators (`>`, `<`)
- Variable initialization
- Maximum and minimum tracking
- Counter variables (`+= 1`)
- Returning lists
- Time and space complexity

## Key Takeaways

- The first element establishes the initial maximum and minimum records.
- A maximum record is broken only when the score is strictly greater.
- A minimum record is broken only when the score is strictly smaller.
- Equal scores do not count as record-breaking performances.
- List slicing (`scores[1:]`) allows us to skip the first element.
- Maximum and minimum records can be tracked simultaneously using one loop.
- The solution takes O(n) time and O(1) auxiliary space.
