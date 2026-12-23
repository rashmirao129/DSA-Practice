
# Number Line Jumps (Kangaroo)

**Platform:** HackerRank  
**Track:** Problem Solving  
**Category:** Implementation  
**Difficulty:** Easy  
**Language:** Python 3 (PyPy 3)  
**Problem:** [Number Line Jumps](https://www.hackerrank.com/challenges/kangaroo/problem)

## Problem Overview

The objective is to determine whether two kangaroos starting at different positions on a number line can reach the same location after the same number of jumps.

Each kangaroo has:

- A starting position.
- A fixed jump distance.

Both kangaroos move in the positive direction.

Return `YES` if they meet at the same position after the same number of jumps. Otherwise, return `NO`.

## Input Format

A single line contains four space-separated integers:

- `x1`: Starting position of the first kangaroo.
- `v1`: Jump distance of the first kangaroo.
- `x2`: Starting position of the second kangaroo.
- `v2`: Jump distance of the second kangaroo.

## Sample Input 0

```text
0 3 4 2
```

## Sample Output 0

```text
YES
```

## Explanation

The first kangaroo starts at position 0 and jumps 3 meters each time.

The second kangaroo starts at position 4 and jumps 2 meters each time.

| Number of Jumps | Kangaroo 1 | Kangaroo 2 |
|---:|---:|---:|
| 0 | 0 | 4 |
| 1 | 3 | 6 |
| 2 | 6 | 8 |
| 3 | 9 | 10 |
| 4 | 12 | 12 |

Both kangaroos meet at position 12 after 4 jumps.

Therefore, the result is `YES`.

## Sample Input 1

```text
0 2 5 3
```

## Sample Output 1

```text
NO
```

## Explanation

The first kangaroo starts behind the second kangaroo and also jumps a shorter distance.

The first kangaroo cannot catch up with the second kangaroo.

Therefore, the result is `NO`.

## Solution Approach

The problem can be solved using mathematical reasoning instead of simulating every jump.

After `k` jumps:

- First kangaroo position = `x1 + k * v1`
- Second kangaroo position = `x2 + k * v2`

For the kangaroos to meet:

`x1 + k * v1 = x2 + k * v2`

Rearranging the equation:

`k = (x2 - x1) / (v1 - v2)`

For a valid meeting:

1. The relative speed must not be zero, unless both kangaroos already start at the same position.
2. The required number of jumps must be a whole number.
3. The required number of jumps must be non-negative.

The modulus operator checks whether the division produces a whole number, while integer division helps verify that the jump count is non-negative.

## Python Solution

```python
#!/bin/python3

import os

def kangaroo(x1, v1, x2, v2):
    distance = x2 - x1
    relative_speed = v1 - v2

    if relative_speed == 0:
        return "YES" if distance == 0 else "NO"

    if distance % relative_speed == 0 and distance // relative_speed >= 0:
        return "YES"

    return "NO"


if __name__ == '__main__':
    fptr = open(os.environ['OUTPUT_PATH'], 'w')

    first_multiple_input = input().rstrip().split()

    x1 = int(first_multiple_input[0])
    v1 = int(first_multiple_input[1])
    x2 = int(first_multiple_input[2])
    v2 = int(first_multiple_input[3])

    result = kangaroo(x1, v1, x2, v2)

    fptr.write(result + '\n')

    fptr.close()
```

## Code Explanation

**1. Calculate the Initial Distance**

```python
distance = x2 - x1
```

Calculates the difference between the starting positions of the two kangaroos.

**2. Calculate the Relative Speed**

```python
relative_speed = v1 - v2
```

Calculates the difference between their jump distances.

**3. Check Whether Both Jump Distances Are Equal**

```python
if relative_speed == 0:
    return "YES" if distance == 0 else "NO"
```

If both kangaroos jump the same distance, the gap between them never changes.

They meet only when their starting positions are already equal.

**4. Check Whether the Required Number of Jumps Is an Integer**

```python
distance % relative_speed == 0
```

The modulus operator checks whether the distance is exactly divisible by the relative speed.

A remainder of zero means the required number of jumps is a whole number.

**5. Check Whether the Jump Count Is Non-Negative**

```python
distance // relative_speed >= 0
```

Checks whether the required number of jumps is zero or positive.

**6. Return the Result**

```python
return "YES"
```

Returns `YES` when both conditions are satisfied.

Otherwise:

```python
return "NO"
```

Returns `NO` when the kangaroos cannot meet at the same time.

## Dry Run

Sample Input:

```text
0 3 4 2
```

Initial values:

- `x1 = 0`
- `v1 = 3`
- `x2 = 4`
- `v2 = 2`

Calculate the initial distance:

`distance = 4 - 0 = 4`

Calculate the relative speed:

`relative_speed = 3 - 2 = 1`

Check whether the relative speed is zero:

`1 == 0` → False

Check whether the distance is divisible by the relative speed:

`4 % 1 == 0` → True

Check whether the number of jumps is non-negative:

`4 // 1 >= 0` → True

Both conditions are satisfied.

Final Output:

```text
YES
```

## Complexity Analysis

- **Time Complexity:** O(1) — only a fixed number of arithmetic operations and conditional checks are performed.
- **Auxiliary Space:** O(1) — only two additional variables are used.

## Concepts Learned

- Python functions
- Function parameters
- Return statements
- Arithmetic operations
- Relative speed
- Algebraic equations
- Modulus operator (`%`)
- Floor division (`//`)
- Conditional statements (`if`)
- Ternary conditional expression
- Boolean expressions
- Time and space complexity

## Key Takeaways

- A kangaroo's position after `k` jumps is its starting position plus its jump distance multiplied by `k`.
- Two kangaroos meet when their positions are equal after the same number of jumps.
- Relative speed helps determine whether the distance between them can close.
- The modulus operator checks whether the required number of jumps is a whole number.
- A negative number of jumps is not possible.
- Mathematical reasoning can eliminate unnecessary loops and simulations.
- The solution takes O(1) time and O(1) auxiliary space.
