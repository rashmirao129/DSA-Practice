
# What's Your Name?

**Platform:** HackerRank  
**Track:** Python  
**Category:** Strings / Functions  
**Difficulty:** Easy  
**Language:** Python 3  
**Problem Link:** [What's Your Name?](https://www.hackerrank.com/challenges/whats-your-name/problem)

---

## Problem Overview

Given the first name and last name of a person on two different lines, print a greeting using both names.

The required output format is:

`Hello firstname lastname! You just delved into python.`

The solution uses a function named `print_full_name()` that accepts two parameters: `first` and `last`.

## Example

**Input:**

```text
Ross
Taylor
```

**Output:**

```text
Hello Ross Taylor! You just delved into python.
```

**Explanation:**

The first name is Ross and the last name is Taylor.

Both names are passed to the `print_full_name()` function, which prints the required greeting.

---

## Solution Approach

The problem is solved using a user-defined function and string concatenation.

1. Define a function named `print_full_name()` with two parameters.
2. Use the `input()` function to read the first name.
3. Read the last name separately.
4. Pass both values to the function.
5. Use string concatenation to combine the greeting and both names.
6. Print the resulting message.

---

## Python Solution

```python
def print_full_name(first, last):
    print("Hello " + first + " " + last + "! You just delved into python.")


if __name__ == '__main__':
    first_name = input()
    last_name = input()
    print_full_name(first_name, last_name)
```

---

## Code Explanation

### 1. Define the Function

```python
def print_full_name(first, last):
```

Defines a function named `print_full_name()` with two parameters.

- `first`: Receives the first name.
- `last`: Receives the last name.

### 2. Print the Greeting

```python
print("Hello " + first + " " + last + "! You just delved into python.")
```

Uses string concatenation to combine the greeting with the first and last names.

### 3. Read the First Name

```python
first_name = input()
```

Reads the first name from standard input.

### 4. Read the Last Name

```python
last_name = input()
```

Reads the last name from standard input.

### 5. Call the Function

```python
print_full_name(first_name, last_name)
```

Passes the two input values as arguments to the function.

The function receives these values through its parameters, `first` and `last`.

---

## Dry Run

**Input:**

```text
Ross
Taylor
```

Initial values:

```python
first_name = "Ross"
last_name = "Taylor"
```

Function call:

```python
print_full_name(first_name, last_name)
```

Inside the function:

```python
first = "Ross"
last = "Taylor"
```

The greeting is constructed and printed.

**Final Output:**

```text
Hello Ross Taylor! You just delved into python.
```

---

## Complexity Analysis

Let `n` represent the combined length of the first and last names.

- **Time Complexity:** O(n), for constructing and printing the greeting.
- **Auxiliary Space:** O(n), for the resulting greeting string.

---

## Concepts Learned

- Python Functions
- Function Definition
- Function Parameters
- Function Arguments
- Function Calls
- String Concatenation
- `input()`
- `print()`
- Variable Scope
- `if __name__ == '__main__'`
- Time and Space Complexity

---

## Key Takeaways

- Functions allow code to be reused with different inputs.
- Parameters receive the values supplied through function arguments.
- Use parameter names inside the function.
- String concatenation joins multiple strings using the `+` operator.
- The `input()` function reads user input as a string.
- The `print()` function displays the required greeting.
