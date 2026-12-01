# Grading Students

**Platform:** HackerRank  
**Track:** Problem Solving  
**Category:** Implementation  
**Problem:** [Grading Students](https://www.hackerrank.com/challenges/grading/problem)  
**Language:** Python 3  
**Difficulty:** Easy

## Problem Overview

Given the grades of students, apply the university's rounding policy.

The grading rules are:

1. Any grade below 38 is a failing grade and is not rounded.
2. If the difference between a grade and the next multiple of 5 is less than 3, round the grade up.
3. Otherwise, keep the original grade.

Return the final grades after applying these rules.

## Example

**Input:**

```text
4
73
67
38
33
```

**Output:**

```text
75
67
40
33
```

## Solution Approach

The problem can be solved using a loop, conditional statements, and the modulo operator.

1. Create an empty list to store the rounded grades.
2. Iterate through every grade in the input list.
3. Check whether the grade is below 38.
4. If it is below 38, keep it unchanged.
5. Otherwise, calculate the remainder using `grade % 5`.
6. If the remainder is greater than or equal to 3, round the grade up to the next multiple of 5.
7. Add the final grade to the result list.
8. Return the result list.

## Python Solution

```python
def gradingStudents(grades):
    result = []

    for grade in grades:
        if grade < 38:
            result.append(grade)
        else:
            remainder = grade % 5

            if remainder >= 3:
                grade += (5 - remainder)

            result.append(grade)

    return result
```

## Code Explanation

### 1. Initializing the Result List

```python
result = []
```

Creates an empty list to store the final grades.

### 2. Iterating Through Grades

```python
for grade in grades:
```

Processes each student's grade individually.

### 3. Checking the Passing Threshold

```python
if grade < 38:
    result.append(grade)
```

Grades below 38 remain unchanged.

### 4. Calculating the Remainder

```python
remainder = grade % 5
```

The modulo operator returns the remainder after dividing the grade by 5.

### 5. Applying the Rounding Rule

```python
if remainder >= 3:
    grade += (5 - remainder)
```

When the remainder is 3 or 4, the grade is rounded up to the next multiple of 5.

### 6. Returning the Result

```python
return result
```

Returns the list containing all final grades.

## Dry Run

For the input grades `[73, 67, 38, 33]`:

| Original Grade | Remainder | Final Grade |
|---:|---:|---:|
| 73 | 3 | 75 |
| 67 | 2 | 67 |
| 38 | 3 | 40 |
| 33 | Not checked | 33 |

## Complexity Analysis

**Time Complexity: O(n)**

Each grade is processed exactly once.

**Auxiliary Space Complexity: O(n)**

The result list stores the final grade for every student.

## Key Concepts Learned

- Python lists
- `for` loops
- Conditional statements (`if`, `else`)
- Modulo operator (`%`)
- Compound assignment operator (`+=`)
- List method (`append()`)
- Functions and return values
- Time and space complexity

## Key Takeaway

The modulo operator helps identify how close a number is to the next multiple. Combining it with conditional statements makes rounding problems simple and efficient.
