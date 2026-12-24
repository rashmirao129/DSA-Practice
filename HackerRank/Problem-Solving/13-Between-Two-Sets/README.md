
# Between Two Sets

**Platform:** HackerRank  
**Track:** Problem Solving  
**Category:** Implementation  
**Difficulty:** Easy  
**Language:** Python 3  
**Problem:** [Between Two Sets](https://www.hackerrank.com/challenges/between-two-sets/problem)

## Problem Overview

The objective is to determine how many integers exist between two given arrays.

A valid integer must satisfy two conditions:

1. Every element in the first array must divide the selected integer evenly.
2. The selected integer must divide every element in the second array evenly.

These integers are called numbers between the two sets.

## Sample Input

```text
2 3
2 4
16 32 96
```

## Sample Output

```text
3
```

## Explanation

The given arrays are:

`a = [2, 4]`

`b = [16, 32, 96]`

The Least Common Multiple (LCM) of the first array is:

`LCM(2, 4) = 4`

The Greatest Common Divisor (GCD) of the second array is:

`GCD(16, 32, 96) = 16`

The multiples of 4 up to 16 are:

`4, 8, 12, 16`

Among these candidates:

- 4 divides 16, 32, and 96.
- 8 divides 16, 32, and 96.
- 12 does not divide 16 evenly.
- 16 divides 16, 32, and 96.

Therefore, the valid integers are:

`4, 8, 16`

The total number of valid integers is 3.

## Solution Approach

The problem can be solved efficiently using LCM and GCD.

1. Calculate the LCM of all elements in the first array.
2. Calculate the GCD of all elements in the second array.
3. Initialize a counter to zero.
4. Start checking multiples of the calculated LCM.
5. Continue while the multiple is less than or equal to the calculated GCD.
6. Use the modulus operator to check whether the GCD is divisible by the current multiple.
7. Increment the counter whenever the condition is satisfied.
8. Move to the next multiple of the LCM.
9. Return the final count.

## Python Solution

```python
#!/bin/python3

import math
import os

def getTotalX(a, b):

    lcm_a = 1

    for num in a:
        lcm_a = lcm_a * num // math.gcd(lcm_a, num)

    gcd_b = b[0]

    for num in b[1:]:
        gcd_b = math.gcd(gcd_b, num)

    count = 0
    multiple = lcm_a

    while multiple <= gcd_b:

        if gcd_b % multiple == 0:
            count += 1

        multiple += lcm_a

    return count


if __name__ == '__main__':
    fptr = open(os.environ['OUTPUT_PATH'], 'w')

    first_multiple_input = input().rstrip().split()

    n = int(first_multiple_input[0])
    m = int(first_multiple_input[1])

    arr = list(map(int, input().rstrip().split()))
    brr = list(map(int, input().rstrip().split()))

    total = getTotalX(arr, brr)

    fptr.write(str(total) + '\n')

    fptr.close()
```

## Code Explanation

**1. Import the Required Modules**

```python
import math
import os
```

- `math` provides the `gcd()` function.
- `os` is used to access the HackerRank output file path.

**2. Define the Function**

```python
def getTotalX(a, b):
```

Defines a function that accepts the two integer arrays.

**3. Initialize the LCM**

```python
lcm_a = 1
```

Initializes the LCM calculation.

**4. Calculate the LCM of the First Array**

```python
for num in a:
    lcm_a = lcm_a * num // math.gcd(lcm_a, num)
```

Iterates through the first array and calculates the LCM using the relationship between LCM and GCD.

**5. Initialize the GCD**

```python
gcd_b = b[0]
```

Starts the GCD calculation with the first element of the second array.

**6. Calculate the GCD of the Second Array**

```python
for num in b[1:]:
    gcd_b = math.gcd(gcd_b, num)
```

Calculates the GCD of all elements in the second array.

**7. Initialize the Counter and Multiple**

```python
count = 0
multiple = lcm_a
```

Creates a counter for valid integers and initializes the first candidate with the LCM.

**8. Check the Multiples**

```python
while multiple <= gcd_b:
```

Checks multiples of the LCM until the GCD is reached.

**9. Check Divisibility**

```python
if gcd_b % multiple == 0:
    count += 1
```

Checks whether the current candidate divides the GCD evenly.

If the remainder is zero, the candidate is valid and the counter increases.

**10. Move to the Next Multiple**

```python
multiple += lcm_a
```

Moves to the next multiple of the LCM.

**11. Return the Result**

```python
return count
```

Returns the total number of valid integers.

## Dry Run

Sample Input:

```text
2 3
2 4
16 32 96
```

Initial arrays:

- `a = [2, 4]`
- `b = [16, 32, 96]`

Calculate the LCM:

`LCM(2, 4) = 4`

Calculate the GCD:

`GCD(16, 32, 96) = 16`

Check the multiples of 4:

| Candidate | GCD % Candidate | Valid? | Count |
|---:|---:|---|---:|
| 4 | 0 | Yes | 1 |
| 8 | 0 | Yes | 2 |
| 12 | 4 | No | 2 |
| 16 | 0 | Yes | 3 |

Final Output:

```text
3
```

## Complexity Analysis

Let:
- `n` represent the number of elements in array `a`.
- `m` represent the number of elements in array `b`.
- `L` represent the LCM of array `a`.
- `G` represent the GCD of array `b`.

- **Time Complexity:** O(n log M + m log M + G/L) — calculates the LCM and GCD, then checks multiples of the LCM up to the GCD.
- **Auxiliary Space:** O(1) — only a constant number of additional variables are used.

## Concepts Learned

- Python functions
- Integer arrays (lists)
- `math` module
- GCD (Greatest Common Divisor)
- LCM (Least Common Multiple)
- `math.gcd()` function
- Arithmetic operations
- Modulus operator (`%`)
- Floor division (`//`)
- `for` loops
- `while` loops
- Conditional statements
- Counter variables
- Mathematical optimization
- Time and space complexity

## Key Takeaways

- LCM finds the smallest number divisible by all elements of an array.
- GCD finds the largest number that divides all elements of an array.
- Every valid number must be a multiple of the LCM of the first array.
- Every valid number must also divide the GCD of the second array.
- The modulus operator checks whether a number divides another evenly.
- Combining LCM and GCD avoids checking every possible integer.
- Mathematical reasoning helps create more efficient algorithms.
