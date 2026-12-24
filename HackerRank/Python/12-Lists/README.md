
# Lists

**Platform:** HackerRank  
**Track:** Python  
**Category:** Basic Data Types  
**Difficulty:** Easy  
**Language:** Python 3  
**Problem:** [Lists](https://www.hackerrank.com/challenges/python-lists/problem)

## Problem Overview

The objective is to practice working with Python lists by executing different list operations based on a sequence of commands.

Start with an empty list and process the given commands in order.

The supported operations are:

- `insert i e`: Insert integer `e` at index `i`.
- `print`: Display the current list.
- `remove e`: Remove the first occurrence of integer `e`.
- `append e`: Add integer `e` at the end of the list.
- `sort`: Sort the list in ascending order.
- `pop`: Remove the last element from the list.
- `reverse`: Reverse the order of the list elements.

For every `print` command, display the current list on a new line.

## Sample Input

```text
12
insert 0 5
insert 1 10
insert 0 6
print
remove 6
append 9
append 1
sort
print
pop
reverse
print
```

## Sample Output

```text
[6, 5, 10]
[1, 5, 9, 10]
[9, 5, 1]
```

## Explanation

Initially, an empty list is created.

1. `insert 0 5` inserts 5 at index 0. Result: `[5]`
2. `insert 1 10` inserts 10 at index 1. Result: `[5, 10]`
3. `insert 0 6` inserts 6 at index 0. Result: `[6, 5, 10]`
4. `print` displays `[6, 5, 10]`.
5. `remove 6` removes the first occurrence of 6. Result: `[5, 10]`
6. `append 9` adds 9 at the end. Result: `[5, 10, 9]`
7. `append 1` adds 1 at the end. Result: `[5, 10, 9, 1]`
8. `sort` sorts the list. Result: `[1, 5, 9, 10]`
9. `print` displays `[1, 5, 9, 10]`.
10. `pop` removes the last element. Result: `[1, 5, 9]`
11. `reverse` reverses the list. Result: `[9, 5, 1]`
12. `print` displays `[9, 5, 1]`.

## Solution Approach

1. Read the number of commands using `input()` and convert it into an integer.
2. Initialize an empty list called `my_list`.
3. Use a `for` loop to process each command.
4. Use `split()` to separate the command into individual parts.
5. Identify the operation using the first element of the split command.
6. Use `if` and `elif` statements to determine which operation must be performed.
7. Convert index and element values into integers using `int()`.
8. Execute the corresponding list method.
9. Print the list whenever the `print` command is encountered.

## Python Solution

```python
if __name__ == '__main__':
    N = int(input())
    my_list = []

    for _ in range(N):
        command = input().split()

        if command[0] == "insert":
            my_list.insert(int(command[1]), int(command[2]))

        elif command[0] == "print":
            print(my_list)

        elif command[0] == "remove":
            my_list.remove(int(command[1]))

        elif command[0] == "append":
            my_list.append(int(command[1]))

        elif command[0] == "sort":
            my_list.sort()

        elif command[0] == "pop":
            my_list.pop()

        elif command[0] == "reverse":
            my_list.reverse()
```

## Code Explanation

**1. Read the Number of Commands**

```python
N = int(input())
```

Reads the number of commands and converts the input string into an integer.

**2. Initialize an Empty List**

```python
my_list = []
```

Creates an empty list to store the elements.

**3. Iterate Through the Commands**

```python
for _ in range(N):
    command = input().split()
```

Uses a `for` loop to process each command.

The `split()` method separates the command into individual strings.

For example:

`insert 0 5` becomes `['insert', '0', '5']`.

**4. Insert an Element**

```python
my_list.insert(int(command[1]), int(command[2]))
```

Inserts an integer at the specified index.

**5. Print the List**

```python
print(my_list)
```

Displays the current list without modifying it.

**6. Remove an Element**

```python
my_list.remove(int(command[1]))
```

Removes the first occurrence of the specified integer.

**7. Append an Element**

```python
my_list.append(int(command[1]))
```

Adds the specified integer to the end of the list.

**8. Sort the List**

```python
my_list.sort()
```

Sorts the list in ascending order.

**9. Pop the Last Element**

```python
my_list.pop()
```

Removes and returns the last element of the list.

**10. Reverse the List**

```python
my_list.reverse()
```

Reverses the order of the existing list elements.

## Dry Run

Sample Input:

```text
12
insert 0 5
insert 1 10
insert 0 6
print
remove 6
append 9
append 1
sort
print
pop
reverse
print
```

| Step | Command | List After Execution |
|---:|---|---|
| 1 | `insert 0 5` | `[5]` |
| 2 | `insert 1 10` | `[5, 10]` |
| 3 | `insert 0 6` | `[6, 5, 10]` |
| 4 | `print` | `[6, 5, 10]` |
| 5 | `remove 6` | `[5, 10]` |
| 6 | `append 9` | `[5, 10, 9]` |
| 7 | `append 1` | `[5, 10, 9, 1]` |
| 8 | `sort` | `[1, 5, 9, 10]` |
| 9 | `print` | `[1, 5, 9, 10]` |
| 10 | `pop` | `[1, 5, 9]` |
| 11 | `reverse` | `[9, 5, 1]` |
| 12 | `print` | `[9, 5, 1]` |

Final Output:

```text
[6, 5, 10]
[1, 5, 9, 10]
[9, 5, 1]
```

## Complexity Analysis

Let `L` represent the current list length.

- **Time Complexity:** Depends on the operation. `append()` and `pop()` take O(1) amortized time, `insert()` and `remove()` take O(L), `sort()` takes O(L log L), and `reverse()` and `print()` take O(L).
- **Auxiliary Space:** O(N) — the list stores the elements added through the commands.

## Concepts Learned

- Python lists
- List initialization
- `insert()` method
- `append()` method
- `remove()` method
- `sort()` method
- `pop()` method
- `reverse()` method
- `print()` function
- `input()` function
- `split()` method
- Integer conversion using `int()`
- `for` loops
- Conditional statements (`if`, `elif`)
- List manipulation
- Time and space complexity

## Key Takeaways

- Lists are ordered and mutable collections in Python.
- `insert()` adds an element at a specified index.
- `append()` adds an element at the end.
- `remove()` deletes the first occurrence of a specified value.
- `sort()` arranges elements in ascending order.
- `pop()` removes and returns the last element.
- `reverse()` reverses the existing list.
- `split()` separates a command into individual parts.
- Multiple list operations can be handled using conditional statements.
- Commands must be executed in the exact order provided.
