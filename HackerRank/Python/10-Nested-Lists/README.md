# Nested Lists

**Platform:** HackerRank  
**Track:** Python  
**Category:** Basic Data Types  
**Problem:** [Nested Lists](https://www.hackerrank.com/challenges/nested-list/problem)

## Problem Overview

The objective is to practice working with nested lists in Python.

Given the names and grades of students in a class, store them in a nested list and identify the student(s) who have the second-lowest grade.

If multiple students have the second-lowest grade, sort their names alphabetically and print each name on a new line.

## Solution Approach

1. Create an empty list to store student names and grades.
2. Read the number of students.
3. Use a loop to read each student's name and grade.
4. Store each student as a nested list containing their name and grade.
5. Use `set()` to remove duplicate grades and `sorted()` to arrange the grades in ascending order.
6. Access the second-lowest distinct grade using index `[1]`.
7. Filter the students who have that grade.
8. Sort their names alphabetically and print each name on a new line.

## Python Solution

```python
if __name__ == '__main__':
    students = []

    for _ in range(int(input())):
        name = input()
        score = float(input())

        students.append([name, score])

    second_lowest = sorted(set(score for name, score in students))[1]

    names = sorted(name for name, score in students if score == second_lowest)

    for name in names:
        print(name)
```

## Output

**Sample Input 0**

```text
5
Harry
37.21
Berry
37.21
Tina
37.2
Akriti
41
Harsh
39
```

**Sample Output 0**

```text
Berry
Harry
```

## Complexity Analysis

- **Time Complexity:** O(n log n) — sorting the distinct grades and matching student names takes O(n log n) time.
- **Auxiliary Space:** O(n) — lists and sets store student records, grades, and matching names.

## Concepts Learned

- Nested lists
- List methods (`append()`)
- `float()` type conversion
- `set()` for removing duplicates
- `sorted()` for sorting
- List indexing
- List comprehensions and generator expressions
- Conditional filtering
- Alphabetical sorting
- Iteration using `for` loops

## Key Takeaways

- Nested lists store related information together.
- `append()` adds elements to a list.
- `set()` removes duplicate grades.
- `sorted()` arranges grades and names in order.
- List comprehensions help filter records based on conditions.
- Multiple students can share the second-lowest grade, so their names must be sorted alphabetically.
