
# Swap Case

**Platform:** HackerRank  
**Track:** Python  
**Category:** Strings  
**Difficulty:** Easy  
**Language:** Python 3  
**Problem:** [Swap Case](https://www.hackerrank.com/challenges/swap-case/problem)

## Problem Overview

The objective is to swap the case of every alphabetic character in a given string.

- Convert lowercase letters into uppercase.
- Convert uppercase letters into lowercase.
- Keep numbers, spaces, and punctuation unchanged.

Return the modified string.

## Example 1

**Input:**

```text
Www.HackerRank.com
```

**Output:**

```text
wWW.hACKERrANK.COM
```

## Example 2

**Input:**

```text
Pythonist 2
```

**Output:**

```text
pYTHONIST 2
```

## Sample Input

```text
HackerRank.com presents "Pythonist 2".
```

## Sample Output

```text
hACKERrANK.COM PRESENTS "pYTHONIST 2".
```

## Explanation

The `swapcase()` method changes the case of every alphabetic character.

- Uppercase letters become lowercase.
- Lowercase letters become uppercase.
- Spaces, numbers, and punctuation remain unchanged.

For example:

`HackerRank` becomes `hACKERrANK`.

`Pythonist` becomes `pYTHONIST`.

Therefore, the modified string is:

`hACKERrANK.COM PRESENTS "pYTHONIST 2".`

## Solution Approach

1. Define a function named `swap_case()` that accepts a string.
2. Use Python's built-in `swapcase()` method to exchange the case of alphabetic characters.
3. Return the modified string.
4. Read the input string using `input()`.
5. Pass the input string to the `swap_case()` function.
6. Print the resulting string.

## Python Solution

```python
def swap_case(s):
    return s.swapcase()


if __name__ == '__main__':
    s = input()
    result = swap_case(s)
    print(result)
```

## Code Explanation

**1. Define the Function**

```python
def swap_case(s):
```

Defines a function named `swap_case` that accepts a string parameter `s`.

**2. Swap the Character Cases**

```python
return s.swapcase()
```

Uses the built-in `swapcase()` method to convert uppercase characters into lowercase and lowercase characters into uppercase.

The modified string is returned to the caller.

**3. Read the Input**

```python
s = input()
```

Reads the string entered by the user.

**4. Call the Function**

```python
result = swap_case(s)
```

Passes the input string to the function and stores the returned string in `result`.

**5. Print the Result**

```python
print(result)
```

Displays the modified string.

## Dry Run

Sample Input:

```text
HackerRank.com presents "Pythonist 2".
```

Character transformations:

| Original | Result |
|---|---|
| `HackerRank` | `hACKERrANK` |
| `.com` | `.COM` |
| `presents` | `PRESENTS` |
| `Pythonist` | `pYTHONIST` |
| `2` | `2` |

Final Output:

```text
hACKERrANK.COM PRESENTS "pYTHONIST 2".
```

## Complexity Analysis

- **Time Complexity:** O(n) — each character in the input string is processed.
- **Auxiliary Space:** O(n) — a new string is created to store the modified characters.

## Concepts Learned

- Python strings
- String methods
- `swapcase()` method
- Function definition using `def`
- Function parameters
- `return` statement
- `input()` function
- `print()` function
- Variable assignment
- String immutability
- Main execution block (`if __name__ == '__main__':`)

## Key Takeaways

- Strings are sequences of characters.
- `swapcase()` converts lowercase letters into uppercase and uppercase letters into lowercase.
- Numbers, spaces, and punctuation remain unchanged.
- Python provides built-in string methods to simplify string manipulation.
- The `return` statement sends the modified string back to the caller.
- Strings are immutable, so `swapcase()` returns a new string rather than modifying the original.
