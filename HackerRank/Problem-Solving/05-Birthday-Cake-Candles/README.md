
# Birthday Cake Candles

**Platform:** HackerRank  
**Problem Link:** [Birthday Cake Candles](https://www.hackerrank.com/challenges/birthday-cake-candles/problem)  
**Domain:** Algorithms – Warmup  
**Difficulty:** Easy  
**Language:** Python 3

---

## Problem Description

You are given an array containing the heights of candles on a birthday cake.

The child can blow out only the tallest candles.

The task is to find the maximum candle height and count how many candles have that height.

The function must return the number of tallest candles.

## Examples

### Example 1

**Input:**

```text
4
3 2 1 3
```

**Output:**

```text
2
```

**Explanation:**

The candle heights are:

`[3, 2, 1, 3]`

The tallest height is 3.

There are two candles with height 3.

Therefore, the function returns 2.

### Example 2

**Input:**

```text
5
5 5 2 1 5
```

**Output:**

```text
3
```

**Explanation:**

The tallest height is 5.

There are three candles with height 5.

Therefore, the function returns 3.

### Example 3

**Input:**

```text
4
1 2 3 4
```

**Output:**

```text
1
```

**Explanation:**

The tallest height is 4, and it occurs only once.

Therefore, the function returns 1.

## Approach: Using max() and count()

The problem can be solved using two Python built-in list operations:

- `max()` – Finds the largest element in the list.
- `count()` – Counts how many times a particular element occurs in the list.

### Step 1: Find the Tallest Candle

```python
tallest = max(candles)
```

The `max()` function returns the largest element from the list.

For example:

```python
candles = [3, 2, 1, 3]

tallest = max(candles)
```

Result:

`tallest = 3`

### Step 2: Count the Tallest Candles

```python
count = candles.count(tallest)
```

The `count()` method returns how many times the specified value appears in the list.

For example:

```python
candles.count(3)
```

Result:

`2`

### Step 3: Return the Count

```python
return count
```

Returns the number of candles having the maximum height.

## Python Solution

```python
def birthdayCakeCandles(candles):

    tallest = max(candles)

    count = candles.count(tallest)

    return count
```

## Complete HackerRank Solution

```python
#!/bin/python3

import os

def birthdayCakeCandles(candles):
    tallest = max(candles)
    count = candles.count(tallest)

    return count


if __name__ == '__main__':
    fptr = open(os.environ['OUTPUT_PATH'], 'w')

    candles_count = int(input().strip())

    candles = list(map(int, input().rstrip().split()))

    result = birthdayCakeCandles(candles)

    fptr.write(str(result) + '\n')

    fptr.close()
```

## Code Explanation

### 1. Function Definition

```python
def birthdayCakeCandles(candles):
```

- `def` defines a function.
- `birthdayCakeCandles` is the function name.
- `candles` is the parameter that receives the candle heights as a list.

### 2. Find the Maximum Height

```python
tallest = max(candles)
```

The `max()` function identifies the tallest candle by finding the largest value in the list.

### 3. Count the Tallest Candles

```python
count = candles.count(tallest)
```

The `count()` method counts the number of occurrences of the maximum height.

### 4. Return the Result

```python
return count
```

Returns the number of tallest candles.

The function returns an integer rather than printing the answer directly because HackerRank's provided code handles the output.

## Understanding Python max() and count()

| Function / Method | Purpose | Example | Result |
|---|---|---|---:|
| `max()` | Finds the largest element | `max([3, 2, 1, 3])` | 3 |
| `count()` | Counts occurrences of a value | `[3, 2, 1, 3].count(3)` | 2 |
| `len()` | Returns the number of elements | `len([3, 2, 1, 3])` | 4 |

## Dry Run

**Input:**

```text
4
3 2 1 3
```

After reading the input:

```python
candles_count = 4
candles = [3, 2, 1, 3]
```

### Step 1: Find the Maximum Height

```python
tallest = max(candles)
```

Calculation:

`max([3, 2, 1, 3]) = 3`

Therefore:

`tallest = 3`

### Step 2: Count the Maximum Height

```python
count = candles.count(tallest)
```

Calculation:

`candles.count(3) = 2`

Therefore:

`count = 2`

### Step 3: Return the Result

```python
return count
```

**Final Output:**

```text
2
```

## Complexity Analysis

Let `n` represent the number of candles.

**Time Complexity: O(n)**

- `max(candles)` traverses the list once to find the largest element.
- `candles.count(tallest)` traverses the list once to count its occurrences.

Therefore, the overall time complexity is O(n).

**Auxiliary Space Complexity: O(1)**

Only two additional variables are used to store the tallest height and its count.

No additional list or collection is created.

## Edge Cases

- All candles have the same height.
- Only one candle is present.
- The tallest candle appears exactly once.
- Multiple candles share the tallest height.
- The tallest candle appears at the beginning or end of the list.

## Key Concepts Learned

- Python Lists
- Functions using `def`
- `max()` function
- `count()` list method
- Finding maximum elements
- Counting occurrences
- Function parameters
- `return` statement
- Input using `input()`
- Type conversion using `map()` and `int()`
- Output using `OUTPUT_PATH`

## Key Takeaway

The main idea behind Birthday Cake Candles is to first identify the tallest candle and then count how many times that height occurs in the list.

Python's `max()` function finds the tallest candle, while the `count()` method determines how many candles have that height.

This approach achieves O(n) time complexity and O(1) auxiliary space.
