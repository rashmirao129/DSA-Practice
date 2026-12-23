
# Finding the Percentage

**Platform:** HackerRank  
**Track:** Python  
**Category:** Basic Data Types  
**Problem:** [Finding the Percentage](https://www.hackerrank.com/challenges/finding-the-percentage/problem)

## Problem Overview

The objective is to calculate the average marks of a particular student using a Python dictionary.

Given the names and marks of students, store each student's marks as a list in a dictionary.

Read the name of the student to query, calculate the average of their marks, and print the result with exactly two decimal places.

## Input Format

- The first line contains the integer `n`, representing the number of students.
- The next `n` lines contain a student's name followed by their marks, separated by spaces.
- The final line contains the name of the student whose average marks must be calculated.

## Sample Input 0

```text
3
Krishna 67 68 69
Arjun 70 98 63
Malika 52 56 60
Malika
```

## Sample Output 0

```text
56.00
```

## Explanation

The marks obtained by Malika are:

`[52.0, 56.0, 60.0]`

Total marks:

`52 + 56 + 60 = 168`

Number of subjects:

`3`

Average:

`168 / 3 = 56.0`

Formatted average:

`56.00`

## Solution Approach

1. Read the number of students using `input()` and convert it into an integer using `int()`.
2. Create an empty dictionary called `student_marks`.
3. Use a `for` loop to read each student's information.
4. Use `split()` to separate the student's name and marks.
5. Use iterable unpacking (`*line`) to collect the marks.
6. Use `map(float, line)` to convert the marks into floating-point numbers.
7. Store each student's name and marks in the dictionary.
8. Read the name of the student to query.
9. Use `sum()` to calculate the total marks and `len()` to count the marks.
10. Divide the total marks by the number of marks to calculate the average.
11. Use f-string formatting with `.2f` to display exactly two decimal places.

## Python Solution

```python
if __name__ == '__main__':
    n = int(input())
    student_marks = {}

    for _ in range(n):
        name, *line = input().split()
        scores = list(map(float, line))
        student_marks[name] = scores

    query_name = input()

    average = sum(student_marks[query_name]) / len(student_marks[query_name])

    print(f"{average:.2f}")
```

## Code Explanation

**1. Read the Number of Students**

```python
n = int(input())
```

Reads the number of student records and converts the input into an integer.

**2. Create an Empty Dictionary**

```python
student_marks = {}
```

Creates a dictionary to store student names as keys and their marks as values.

**3. Read Student Records**

```python
for _ in range(n):
    name, *line = input().split()
```

Uses a loop to read each student's information.

The first value is assigned to `name`, while `*line` collects the remaining marks.

**4. Convert Marks into Floating-Point Numbers**

```python
scores = list(map(float, line))
```

Converts the marks from strings into floating-point numbers and stores them in a list.

**5. Store Student Information**

```python
student_marks[name] = scores
```

Stores the student's name and corresponding marks as a key-value pair in the dictionary.

**6. Read the Query Name**

```python
query_name = input()
```

Reads the name of the student whose average needs to be calculated.

**7. Calculate the Average**

```python
average = sum(student_marks[query_name]) / len(student_marks[query_name])
```

- `student_marks[query_name]` retrieves the queried student's marks.
- `sum()` calculates the total marks.
- `len()` counts the number of marks.
- Division calculates the average.

**8. Print the Formatted Average**

```python
print(f"{average:.2f}")
```

Uses f-string formatting to display exactly two digits after the decimal point.

## Dry Run

Sample Input:

```text
3
Krishna 67 68 69
Arjun 70 98 63
Malika 52 56 60
Malika
```

Dictionary after reading the records:

```python
{
    'Krishna': [67.0, 68.0, 69.0],
    'Arjun': [70.0, 98.0, 63.0],
    'Malika': [52.0, 56.0, 60.0]
}
```

Queried student:

`Malika`

Retrieved marks:

`[52.0, 56.0, 60.0]`

| Operation | Result |
|---|---:|
| Total marks | 168.0 |
| Number of marks | 3 |
| Average | 56.0 |
| Formatted average | 56.00 |

Final Output:

```text
56.00
```

## Complexity Analysis

- **Time Complexity:** O(n) — each student's three marks are read and stored, followed by a constant-size average calculation.
- **Auxiliary Space:** O(n) — the dictionary stores the marks for all `n` students.

## Concepts Learned

- Python dictionaries
- Key-value pairs
- Dictionary access using keys
- `input()` and `split()`
- Iterable unpacking using `*`
- `map()` function
- `float()` conversion
- `list()` function
- `sum()` function
- `len()` function
- Arithmetic mean (average)
- f-string formatting
- Floating-point numbers
- Main execution block (`if __name__ == '__main__':`)

## Key Takeaways

- Dictionaries store information using key-value pairs.
- Lists can be stored as dictionary values.
- Iterable unpacking (`*`) collects multiple values into a list.
- `map()` can convert multiple input values into floating-point numbers.
- `sum()` calculates the total, while `len()` counts the elements.
- Average is calculated by dividing the total by the number of values.
- The `.2f` format specifier displays exactly two digits after the decimal point.
