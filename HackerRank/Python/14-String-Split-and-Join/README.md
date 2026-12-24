
# String Split and Join

**Platform:** HackerRank  
**Track:** Python  
**Category:** Strings  
**Difficulty:** Easy  
**Language:** Python 3  
**Problem:** [String Split and Join](https://www.hackerrank.com/challenges/python-string-split-and-join/problem)

## Problem Overview

The objective is to split a given string into individual words using spaces as separators and join those words using a hyphen (`-`).

Given a string containing space-separated words:

1. Split the string into individual words.
2. Join the words using a hyphen.
3. Return the resulting string.

## Sample Input

```text
this is a string
```

## Sample Output

```text
this-is-a-string
```

## Explanation

The given string is:

`this is a string`

First, use the `split()` method to separate the words:

```python
['this', 'is', 'a', 'string']
```

Next, use the `join()` method with a hyphen as the separator.

Result:

`this-is-a-string`

## Solution Approach

1. Define a function named `split_and_join()` that accepts a string.
2. Use the `split()` method to separate the input string into individual words.
3. Use the `join()` method with a hyphen (`-`) as the separator.
4. Return the resulting string.
5. Read the input using `input()`.
6. Call the `split_and_join()` function.
7. Print the returned result.

## Python Solution

```python
def split_and_join(line):
    return "-".join(line.split())


if __name__ == '__main__':
    line = input()
    result = split_and_join(line)
    print(result)
```

## Code Explanation

**1. Define the Function**

```python
def split_and_join(line):
```

Defines a function named `split_and_join` that accepts a string parameter called `line`.

**2. Split and Join the String**

```python
return "-".join(line.split())
```

This statement performs two operations:

- `line.split()` separates the string into a list of words.
- `"-".join()` combines the words using a hyphen as the separator.

The resulting string is returned by the function.

**3. Read the Input**

```python
line = input()
```

Reads the space-separated string entered by the user.

**4. Call the Function**

```python
result = split_and_join(line)
```

Passes the input string to the function and stores the returned string in `result`.

**5. Print the Result**

```python
print(result)
```

Displays the modified string.

## Dry Run

Input:

```text
this is a string
```

| Step | Operation | Result |
|---|---|---|
| 1 | Read input | `"this is a string"` |
| 2 | `line.split()` | `['this', 'is', 'a', 'string']` |
| 3 | `"-".join(...)` | `"this-is-a-string"` |
| 4 | `print(result)` | `this-is-a-string` |

Final Output:

```text
this-is-a-string
```

## Complexity Analysis

- **Time Complexity:** O(n) — splitting and joining process the characters of the input string.
- **Auxiliary Space:** O(n) — the list of words and resulting string require additional storage.

## Concepts Learned

- Python strings
- `split()` method
- `join()` method
- String manipulation
- Lists
- Iterables
- String separators
- Function definition using `def`
- Function parameters
- `return` statement
- `input()` function
- `print()` function
- Main execution block (`if __name__ == '__main__':`)

## Key Takeaways

- `split()` separates a string into a list of words.
- `join()` combines multiple strings into one string.
- The separator is placed between each element during joining.
- `"-".join()` connects words using hyphens.
- `split()` without an argument handles consecutive whitespace.
- Strings are immutable, so these operations produce new objects.
- Combining `split()` and `join()` makes string transformations simple.
