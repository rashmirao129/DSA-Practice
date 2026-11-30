
# Mini-Max Sum

**Platform:** HackerRank  
**Problem Link:** [Mini-Max Sum](https://www.hackerrank.com/challenges/mini-max-sum/problem)  
**Domain:** Algorithms – Warmup  
**Difficulty:** Easy  
**Language:** Python 3

---

## Problem Description

Given an array of five positive integers, calculate the minimum and maximum values that can be obtained by summing exactly four of the five integers.

Print the minimum sum and maximum sum as two space-separated integers on a single line.

The function does not need to return a value. It must print the results.

## Example

**Input:**

```text
1 2 3 4 5
```

**Output:**

```text
10 14
```

**Explanation:**

The array contains:

`[1, 2, 3, 4, 5]`

There are five possible sums, each excluding one element:

| Excluded Element | Calculation | Sum |
|---:|---|---:|
| 1 | 2 + 3 + 4 + 5 | 14 |
| 2 | 1 + 3 + 4 + 5 | 13 |
| 3 | 1 + 2 + 4 + 5 | 12 |
| 4 | 1 + 2 + 3 + 5 | 11 |
| 5 | 1 + 2 + 3 + 4 | 10 |

The minimum sum is 10.

The maximum sum is 14.

## Approach: Total Sum with Minimum and Maximum

Instead of calculating all five possible combinations separately, we can calculate the sum of all elements once.

Then:

- Minimum sum = Total sum - Largest element.
- Maximum sum = Total sum - Smallest element.

### Step 1: Calculate the Total Sum

```python
total = sum(arr)
```

The `sum()` function calculates the sum of all elements in the array.

For example:

```python
arr = [1, 2, 3, 4, 5]

total = sum(arr)
```

Result:

`total = 15`

### Step 2: Calculate the Minimum Sum

```python
minimum_sum = total - max(arr)
```

To obtain the minimum sum of four elements, exclude the largest element.

Example:

`15 - 5 = 10`

### Step 3: Calculate the Maximum Sum

```python
maximum_sum = total - min(arr)
```

To obtain the maximum sum of four elements, exclude the smallest element.

Example:

`15 - 1 = 14`

### Step 4: Print Both Results

```python
print(minimum_sum, maximum_sum)
```

Prints the minimum sum first and the maximum sum second, separated by a space.

## Python Solution

```python
def miniMaxSum(arr):
    total = sum(arr)

    minimum_sum = total - max(arr)
    maximum_sum = total - min(arr)

    print(minimum_sum, maximum_sum)


if __name__ == '__main__':
    arr = list(map(int, input().rstrip().split()))

    miniMaxSum(arr)
```

## Code Explanation

### 1. Define the Function

```python
def miniMaxSum(arr):
```

- `def` defines a function.
- `miniMaxSum` is the function name.
- `arr` is the parameter that receives the input array.

### 2. Calculate the Total

```python
total = sum(arr)
```

The `sum()` function adds all the elements in the array.

### 3. Find the Minimum Sum

```python
minimum_sum = total - max(arr)
```

The `max()` function returns the largest element.

Subtracting this element from the total gives the minimum possible sum of four elements.

### 4. Find the Maximum Sum

```python
maximum_sum = total - min(arr)
```

The `min()` function returns the smallest element.

Subtracting this element from the total gives the maximum possible sum of four elements.

### 5. Print the Results

```python
print(minimum_sum, maximum_sum)
```

Prints both results on the same line, separated by a space.

The output order matters: minimum first, maximum second.

## Understanding Python Built-in Functions

| Function | Purpose | Example | Result |
|---|---|---|---:|
| `sum()` | Calculates the total | `sum([1, 2, 3])` | 6 |
| `min()` | Finds the smallest element | `min([1, 2, 3])` | 1 |
| `max()` | Finds the largest element | `max([1, 2, 3])` | 3 |
| `print()` | Displays output | `print(10, 14)` | `10 14` |

## Dry Run

**Input:**

```text
1 2 3 4 5
```

Initial array:

```python
arr = [1, 2, 3, 4, 5]
```

### Step 1: Calculate Total

```python
total = sum(arr)
```

Calculation:

`1 + 2 + 3 + 4 + 5 = 15`

Therefore:

`total = 15`

### Step 2: Calculate Minimum Sum

```python
minimum_sum = total - max(arr)
```

Calculation:

`15 - 5 = 10`

Therefore:

`minimum_sum = 10`

### Step 3: Calculate Maximum Sum

```python
maximum_sum = total - min(arr)
```

Calculation:

`15 - 1 = 14`

Therefore:

`maximum_sum = 14`

### Step 4: Print the Results

```python
print(minimum_sum, maximum_sum)
```

**Final Output:**

```text
10 14
```

## Complexity Analysis

Let `n` represent the number of elements in the array.

**Time Complexity: O(n)**

- `sum(arr)` traverses the array.
- `max(arr)` traverses the array.
- `min(arr)` traverses the array.

Each operation takes linear time.

Therefore, the overall time complexity is O(n).

**Auxiliary Space Complexity: O(1)**

Only a fixed number of variables are used. No additional array or collection is created.

## Understanding Large Integers in Python

The problem mentions the possibility of integer overflow.

Languages such as Java may require a `long` data type when calculating large sums.

Python integers automatically support arbitrarily large values, subject to available memory.

Therefore, a separate `long` data type is not required in Python.

## Edge Cases

- All five elements are identical.
- The smallest element appears more than once.
- The largest element appears more than once.
- The array contains very large positive integers.
- The maximum and minimum elements are located at different positions.

## Key Concepts Learned

- Python functions
- Lists
- Array traversal
- `sum()` function
- `min()` function
- `max()` function
- Mathematical optimization
- Input using `input()`
- String manipulation using `rstrip()` and `split()`
- Type conversion using `map()` and `int()`
- Output using `print()`
- Python integer handling
- Time and space complexity

## Key Takeaway

Instead of calculating every possible combination of four elements, we can calculate the total sum once.

Subtracting the largest element gives the minimum sum, while subtracting the smallest element gives the maximum sum.

This approach simplifies the problem and achieves O(n) time complexity with O(1) auxiliary space.
