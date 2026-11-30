
# Write a Function – Leap Year

**Platform:** HackerRank  
**Problem Link:** [Write a function](https://www.hackerrank.com/challenges/write-a-function/problem)  
**Domain:** Python – Introduction  
**Difficulty:** Easy  
**Language:** Python 3

---

## Problem Description

Given a year, determine whether it is a leap year.

A leap year contains 366 days instead of the usual 365 days, with an additional day (February 29).

The function must return a Boolean value:

- `True` if the year is a leap year.
- `False` otherwise.

## Leap Year Rules

The Gregorian calendar follows three rules:

1. A year divisible by 4 is a leap year.
2. A year divisible by 100 is not a leap year, unless it is also divisible by 400.
3. A year divisible by 400 is always a leap year.

### Examples

| Year | Divisible by 4 | Divisible by 100 | Divisible by 400 | Leap Year? |
|---:|---|---|---|---|
| 1990 | No | No | No | False |
| 2024 | Yes | No | No | True |
| 1900 | Yes | Yes | No | False |
| 2000 | Yes | Yes | Yes | True |

## Examples

### Example 1

**Input:**

```text
1990
```

**Output:**

```text
False
```

**Explanation:**

1990 is not divisible by 4, so it is not a leap year.

### Example 2

**Input:**

```text
2024
```

**Output:**

```text
True
```

**Explanation:**

2024 is divisible by 4 but not by 100, so it is a leap year.

### Example 3

**Input:**

```text
1900
```

**Output:**

```text
False
```

**Explanation:**

1900 is divisible by 100 but not by 400, so it is not a leap year.

### Example 4

**Input:**

```text
2000
```

**Output:**

```text
True
```

**Explanation:**

2000 is divisible by 400, so it is a leap year.

## Approach: Conditional Statements and Modulo Operator

The problem can be solved using `if`, `elif`, and `else` statements along with Python's modulo operator (`%`).

### Step 1: Initialize the Boolean Variable

```python
leap = False
```

Initially, the year is assumed not to be a leap year.

### Step 2: Check Divisibility by 400

```python
if year % 400 == 0:
    leap = True
```

A year divisible by 400 is always a leap year.

### Step 3: Check Divisibility by 100

```python
elif year % 100 == 0:
    leap = False
```

A year divisible by 100 but not by 400 is not a leap year.

### Step 4: Check Divisibility by 4

```python
elif year % 4 == 0:
    leap = True
```

A year divisible by 4, but not by 100, is a leap year.

### Step 5: Handle Other Years

```python
else:
    leap = False
```

If none of the previous conditions is satisfied, the year is not a leap year.

### Step 6: Return the Result

```python
return leap
```

Returns the Boolean value representing whether the year is a leap year.

## Python Solution

```python
def is_leap(year):
    leap = False

    if year % 400 == 0:
        leap = True
    elif year % 100 == 0:
        leap = False
    elif year % 4 == 0:
        leap = True
    else:
        leap = False

    return leap


year = int(input())
print(is_leap(year))
```

## Code Explanation

### 1. Define the Function

```python
def is_leap(year):
```

- `def` defines a function.
- `is_leap` is the function name.
- `year` is the parameter that receives the year.

### 2. Initialize a Boolean Variable

```python
leap = False
```

Creates a Boolean variable and initially assigns `False`.

### 3. Modulo Operator

```python
year % 4 == 0
```

The modulo operator (`%`) returns the remainder after division.

A remainder of zero indicates that the year is evenly divisible by the given number.

### 4. Conditional Statements

- `if` checks the first condition.
- `elif` checks another condition if the previous condition is false.
- `else` executes when all previous conditions are false.

### 5. Return Statement

```python
return leap
```

Returns the calculated Boolean value from the function.

### 6. Read Input and Call the Function

```python
year = int(input())
print(is_leap(year))
```

Reads the year, converts it to an integer, calls the function, and prints its result.

## Dry Run

### Example 1: Year 1990

```text
Input: 1990
```

| Condition | Result |
|---|---|
| `1990 % 400 == 0` | False |
| `1990 % 100 == 0` | False |
| `1990 % 4 == 0` | False |

The `else` block executes.

```python
leap = False
```

**Output:**

```text
False
```

### Example 2: Year 2024

```text
Input: 2024
```

| Condition | Result |
|---|---|
| `2024 % 400 == 0` | False |
| `2024 % 100 == 0` | False |
| `2024 % 4 == 0` | True |

The third condition executes.

```python
leap = True
```

**Output:**

```text
True
```

### Example 3: Year 1900

```text
Input: 1900
```

| Condition | Result |
|---|---|
| `1900 % 400 == 0` | False |
| `1900 % 100 == 0` | True |

The second condition executes.

```python
leap = False
```

**Output:**

```text
False
```

### Example 4: Year 2000

```text
Input: 2000
```

| Condition | Result |
|---|---|
| `2000 % 400 == 0` | True |

The first condition executes.

```python
leap = True
```

**Output:**

```text
True
```

## Complexity Analysis

**Time Complexity: O(1)**

Only a fixed number of divisibility checks are performed, regardless of the input year.

**Auxiliary Space Complexity: O(1)**

Only a fixed number of variables are used.

## Edge Cases

- A year divisible by 4 but not by 100, such as 2024.
- A year divisible by 100 but not by 400, such as 1900.
- A year divisible by 400, such as 2000.
- A year not divisible by 4, such as 1990.

## Key Concepts Learned

- Python functions
- Function definition using `def`
- Function parameters
- Return statement
- Boolean values (`True` and `False`)
- Modulo operator (`%`)
- Equality operator (`==`)
- Conditional statements (`if`, `elif`, `else`)
- Input using `input()`
- Integer conversion using `int()`
- Output using `print()`

## Key Takeaway

A leap year is determined using three divisibility rules.

A year must be divisible by 4, except century years, which must also be divisible by 400.

Using the modulo operator and conditional statements allows us to implement these rules efficiently.

This solution achieves O(1) time complexity and O(1) auxiliary space complexity.
