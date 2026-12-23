
# Array or List Traversal

**Platform:** GeeksforGeeks  
**Track:** Data Structures and Algorithms  
**Category:** Arrays  
**Difficulty:** Basic  
**Language:** Java  
**Problem:** [Array or List Traversal](https://www.geeksforgeeks.org/problems/array-traversal/1)

## Problem Overview

The objective is to traverse a given integer array and print all its elements in a single line, separated by spaces.

The elements must be printed in their original order.

**Important:** Do not add a new line at the end of the output.

## Example 1

**Input:**

```text
arr = [54, 43, 2, 1, 5]
```

**Output:**

```text
54 43 2 1 5
```

**Explanation:**

Traverse the array from the first element to the last and print each element separated by a space.

## Example 2

**Input:**

```text
arr = [324, 5, 2, 2]
```

**Output:**

```text
324 5 2 2
```

**Explanation:**

All elements are printed in their original order with a single space between them.

## Solution Approach

1. Define a method named `arrayTraversal()` that accepts an integer array.
2. Use a `for` loop to traverse the array from index 0 to the last index.
3. Check whether the current index is greater than zero.
4. If it is, print a space before the current element.
5. Print the array element using `System.out.print()`.
6. Continue until all elements have been printed.

Using `System.out.print()` ensures that no additional newline is added at the end.

## Java Solution

```java
class Solution {
    public void arrayTraversal(int[] arr) {

        for (int i = 0; i < arr.length; i++) {

            if (i > 0) {
                System.out.print(" ");
            }

            System.out.print(arr[i]);
        }
    }
}
```

## Code Explanation

**1. Define the Method**

```java
public void arrayTraversal(int[] arr)
```

Defines a method that accepts an integer array and prints its elements.

The `void` return type indicates that the method does not return a value.

**2. Traverse the Array**

```java
for (int i = 0; i < arr.length; i++)
```

Uses a `for` loop to visit every array index, starting at zero and ending at `arr.length - 1`.

**3. Print a Space Between Elements**

```java
if (i > 0) {
    System.out.print(" ");
}
```

Checks whether the current index is greater than zero.

A space is printed before every element except the first one, preventing leading and trailing spaces.

**4. Print the Current Element**

```java
System.out.print(arr[i]);
```

Prints the element at the current index without automatically adding a new line.

## Dry Run

Input:

```text
arr = [54, 43, 2, 1, 5]
```

| Iteration | Index | Element | Output |
|---|---:|---:|---|
| 1 | 0 | 54 | 54 |
| 2 | 1 | 43 | 54 43 |
| 3 | 2 | 2 | 54 43 2 |
| 4 | 3 | 1 | 54 43 2 1 |
| 5 | 4 | 5 | 54 43 2 1 5 |

Final Output:

```text
54 43 2 1 5
```

## Complexity Analysis

- **Time Complexity:** O(n) — every element in the array is visited exactly once.
- **Auxiliary Space:** O(1) — only a constant amount of additional memory is used.

## Concepts Learned

- Arrays
- Array indexing
- Array traversal
- `for` loops
- Array length (`arr.length`)
- `System.out.print()`
- `System.out.println()`
- Conditional statements
- Space-separated output
- Time and space complexity

## Key Takeaways

- Array traversal means visiting each element in an array one by one.
- Array indexing starts from zero.
- `arr.length` returns the number of elements in an array.
- A `for` loop can be used to traverse an array sequentially.
- `System.out.print()` prints without automatically adding a new line.
- Checking `i > 0` helps print spaces between elements without adding leading or trailing spaces.
- The solution takes O(n) time and O(1) auxiliary space.
