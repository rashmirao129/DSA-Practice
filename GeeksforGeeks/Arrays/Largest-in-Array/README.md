
# Largest in Array

**Platform:** GeeksforGeeks  
**Problem Link:** [Largest in Array](https://www.geeksforgeeks.org/problems/largest-element-in-array4009/1)  
**Difficulty:** Basic  
**Topic:** Arrays  
**Language:** Java

---

## Problem Description

Given an integer array `arr[]`, find the largest element and return it.

The task is to traverse the array, compare its elements, and identify the maximum value.

## Examples

### Example 1

**Input:**

```text
arr[] = [1, 8, 7, 56, 90]
```

**Output:**

```text
90
```

**Explanation:**

The largest element in the given array is 90.

### Example 2

**Input:**

```text
arr[] = [5, 5, 5, 5]
```

**Output:**

```text
5
```

**Explanation:**

All elements are equal, so the largest element is 5.

### Example 3

**Input:**

```text
arr[] = [10]
```

**Output:**

```text
10
```

**Explanation:**

The array contains only one element, so that element is automatically the largest.

## Approach: Array Traversal

The problem can be solved by traversing the array using a `for` loop and maintaining a variable to store the largest value found so far.

### Step 1: Initialize the Maximum Value

```java
int max = arr[0];
```

Assume that the first element is the largest element initially.

### Step 2: Traverse the Array

```java
for (int i = 1; i < arr.length; i++)
```

Start from index 1 because the first element has already been considered.

The loop visits every remaining element in the array.

### Step 3: Compare the Elements

```java
if (arr[i] > max) {
    max = arr[i];
}
```

Compare the current array element with the maximum value found so far.

If the current element is greater, update `max`.

### Step 4: Return the Largest Element

```java
return max;
```

After traversing the entire array, return the maximum value.

## Java Solution

```java
class Solution {
    public static int largest(int[] arr) {

        int max = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        return max;
    }
}
```

## Code Explanation

### 1. Method Declaration

```java
public static int largest(int[] arr)
```

- `public`: Makes the method accessible.
- `static`: Allows the method to be called without creating an object of the class.
- `int`: Specifies that the method returns an integer.
- `largest`: Method name.
- `int[] arr`: Accepts an integer array as the parameter.

### 2. Initialize the Maximum Value

```java
int max = arr[0];
```

Stores the first element of the array as the initial maximum value.

Initializing with the first element is important because the array can contain negative numbers.

For example:

```java
int[] arr = {-10, -5, -20};
```

The largest element is `-5`.

If we initialized `max` to zero, the result would be incorrect.

### 3. For Loop

```java
for (int i = 1; i < arr.length; i++)
```

- `int i = 1`: Starts the loop at the second element.
- `i < arr.length`: Continues while the index is within the array.
- `i++`: Increments the index after each iteration.

### 4. If Condition

```java
if (arr[i] > max)
```

Checks whether the current element is greater than the maximum value.

### 5. Update the Maximum

```java
max = arr[i];
```

Updates the maximum value whenever a larger element is found.

### 6. Return Statement

```java
return max;
```

Returns the largest element after the entire array has been traversed.

## Dry Run – Example 1

**Input:**

```text
arr[] = [1, 8, 7, 56, 90]
```

Initially:

```java
max = arr[0];
max = 1;
```

Now traverse the remaining elements.

| Iteration | Index `i` | Current Element | Comparison | Updated Maximum |
|---:|---:|---:|---|---:|
| Initial | 0 | 1 | Initial value | 1 |
| 1 | 1 | 8 | 8 > 1 | 8 |
| 2 | 2 | 7 | 7 > 8? No | 8 |
| 3 | 3 | 56 | 56 > 8 | 56 |
| 4 | 4 | 90 | 90 > 56 | 90 |

After traversing all elements:

```java
return max;
```

**Output:**

```text
90
```

## Dry Run – Example 2

**Input:**

```text
arr[] = [5, 5, 5, 5]
```

Initially:

```java
max = 5;
```

| Index | Current Element | Comparison | Maximum |
|---:|---:|---|---:|
| 1 | 5 | 5 > 5? No | 5 |
| 2 | 5 | 5 > 5? No | 5 |
| 3 | 5 | 5 > 5? No | 5 |

No element is greater than the current maximum.

**Output:**

```text
5
```

## Dry Run – Example 3

**Input:**

```text
arr[] = [10]
```

Initially:

```java
max = arr[0];
max = 10;
```

The loop starts with `i = 1`.

The condition:

```java
i < arr.length
```

becomes:

```java
1 < 1
```

This is false, so the loop does not execute.

The method directly returns `max`.

**Output:**

```text
10
```

## Complexity Analysis

Let `n` represent the number of elements in the array.

**Time Complexity: O(n)**

The algorithm traverses the array once and checks every element.

Therefore, the time complexity is O(n).

**Auxiliary Space Complexity: O(1)**

Only two variables, `max` and `i`, are used.

No additional array or data structure is created.

Therefore, the auxiliary space complexity is O(1).

## Edge Cases

- An array containing only one element.
- An array containing identical elements.
- An array containing negative numbers.
- An array containing positive and negative numbers.
- The largest element appearing at the first index.
- The largest element appearing at the last index.

## Key Concepts Learned

- Java Arrays
- Array declaration and initialization
- Array indexing
- `arr[0]`
- `arr.length`
- Array traversal
- `for` loop
- `if` condition
- Comparison operator (`>`)
- Variable initialization
- Variable assignment
- Maximum element calculation
- Return statement

## Key Takeaway

Finding the largest element in an array does not require sorting the array.

By initializing a maximum variable with the first element and comparing every remaining element against it, we can find the largest value in a single traversal.

This approach achieves O(n) time complexity and O(1) auxiliary space.
