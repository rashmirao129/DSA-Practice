
# Min and Max in Array

**Platform:** GeeksforGeeks  
**Problem Link:** [Min and Max in Array](https://www.geeksforgeeks.org/problems/min-element-in-array/1)  
**Difficulty:** Basic  
**Topic:** Arrays  
**Language:** Java

---

## Problem Description

Given an integer array `arr[]`, find the minimum and maximum elements in the array.

The method must return both values in an `ArrayList<Integer>` in the following order:

1. Minimum element
2. Maximum element

## Examples

### Example 1

**Input:**

```text
arr[] = [1, 4, 3, 5, 8, 6]
```

**Output:**

```text
[1, 8]
```

**Explanation:**

The minimum element is 1, and the maximum element is 8.

### Example 2

**Input:**

```text
arr[] = [12, 3, 15, 7, 9]
```

**Output:**

```text
[3, 15]
```

**Explanation:**

The minimum element is 3, and the maximum element is 15.

### Example 3

**Input:**

```text
arr[] = [10]
```

**Output:**

```text
[10, 10]
```

**Explanation:**

The array contains only one element. Therefore, both the minimum and maximum elements are 10.

## Approach: Single Array Traversal

The problem can be solved by traversing the array once while maintaining two variables:

- `min`: Stores the smallest element found so far.
- `max`: Stores the largest element found so far.

Instead of sorting the array or traversing it separately for minimum and maximum, both values can be identified during the same traversal.

### Step 1: Initialize Minimum and Maximum

```java
int min = arr[0];
int max = arr[0];
```

Initially, assume that the first element is both the minimum and maximum.

### Step 2: Traverse the Array

```java
for (int i = 1; i < arr.length; i++)
```

Start from index 1 because the first element has already been considered.

Continue until all remaining elements have been visited.

### Step 3: Find the Minimum

```java
if (arr[i] < min) {
    min = arr[i];
}
```

Compare the current element with the minimum value.

If the current element is smaller, update `min`.

### Step 4: Find the Maximum

```java
if (arr[i] > max) {
    max = arr[i];
}
```

Compare the current element with the maximum value.

If the current element is greater, update `max`.

### Step 5: Store Both Values in an ArrayList

```java
ArrayList<Integer> result = new ArrayList<>();

result.add(min);
result.add(max);
```

Create an ArrayList and add the minimum first, followed by the maximum.

### Step 6: Return the Result

```java
return result;
```

Return the ArrayList containing both values.

## Java Solution

```java
import java.util.ArrayList;

class Solution {
    public ArrayList<Integer> getMinMax(int[] arr) {

        int min = arr[0];
        int max = arr[0];

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] < min) {
                min = arr[i];
            }

            if (arr[i] > max) {
                max = arr[i];
            }
        }

        ArrayList<Integer> result = new ArrayList<>();

        result.add(min);
        result.add(max);

        return result;
    }
}
```

## Code Explanation

### 1. Method Declaration

```java
public ArrayList<Integer> getMinMax(int[] arr)
```

- `public`: Makes the method accessible.
- `ArrayList<Integer>`: Specifies the return type.
- `getMinMax`: Method name.
- `int[] arr`: Accepts an integer array as input.

### 2. Initialize Minimum and Maximum

```java
int min = arr[0];
int max = arr[0];
```

Both variables initially store the first array element.

This provides a valid starting value for comparison.

### 3. For Loop

```java
for (int i = 1; i < arr.length; i++)
```

- `int i = 1`: Starts from the second element.
- `i < arr.length`: Checks whether the index is within the array.
- `i++`: Increments the index after each iteration.

### 4. Minimum Comparison

```java
if (arr[i] < min) {
    min = arr[i];
}
```

Updates the minimum whenever a smaller element is found.

### 5. Maximum Comparison

```java
if (arr[i] > max) {
    max = arr[i];
}
```

Updates the maximum whenever a larger element is found.

Two separate `if` conditions are used because minimum and maximum values are checked independently.

### 6. Create an ArrayList

```java
ArrayList<Integer> result = new ArrayList<>();
```

Creates an empty ArrayList that can store Integer objects.

`Integer` is the wrapper class for Java's primitive `int` data type.

### 7. Add the Results

```java
result.add(min);
result.add(max);
```

The `add()` method appends elements to the ArrayList.

The minimum is added first, followed by the maximum.

### 8. Return the ArrayList

```java
return result;
```

Returns the collection containing the two calculated values.

## Dry Run – Example 1

**Input:**

```text
arr[] = [1, 4, 3, 5, 8, 6]
```

Initially:

```java
min = arr[0];  // 1
max = arr[0];  // 1
```

Now traverse the remaining elements.

| Iteration | Index | Current Element | Minimum | Maximum |
|---:|---:|---:|---:|---:|
| Initial | 0 | 1 | 1 | 1 |
| 1 | 1 | 4 | 1 | 4 |
| 2 | 2 | 3 | 1 | 4 |
| 3 | 3 | 5 | 1 | 5 |
| 4 | 4 | 8 | 1 | 8 |
| 5 | 5 | 6 | 1 | 8 |

After processing every element:

```java
result.add(min);
result.add(max);
```

**Final Output:**

```text
[1, 8]
```

## Dry Run – Example 2

**Input:**

```text
arr[] = [12, 3, 15, 7, 9]
```

Initially:

```java
min = 12;
max = 12;
```

| Iteration | Index | Current Element | Minimum | Maximum |
|---:|---:|---:|---:|---:|
| Initial | 0 | 12 | 12 | 12 |
| 1 | 1 | 3 | 3 | 12 |
| 2 | 2 | 15 | 3 | 15 |
| 3 | 3 | 7 | 3 | 15 |
| 4 | 4 | 9 | 3 | 15 |

**Final Output:**

```text
[3, 15]
```

## Dry Run – Example 3

**Input:**

```text
arr[] = [10]
```

Initially:

```java
min = 10;
max = 10;
```

The loop does not execute because the array contains only one element.

Both values are added to the result:

```java
result.add(10);
result.add(10);
```

**Final Output:**

```text
[10, 10]
```

## Complexity Analysis

Let `n` represent the number of elements in the array.

**Time Complexity: O(n)**

The algorithm traverses the array exactly once.

Both minimum and maximum values are calculated during the same traversal.

**Auxiliary Space Complexity: O(1)**

Only a fixed number of working variables are used.

The returned ArrayList stores exactly two elements, so its size is constant.

## Edge Cases

- An array containing only one element.
- An array containing identical elements.
- An array with the minimum element at the first index.
- An array with the maximum element at the last index.
- An array with the maximum element at the first index.
- An array with the minimum element at the last index.

## Key Concepts Learned

- Java Arrays
- Array traversal
- Array indexing
- `arr[0]`
- `arr.length`
- Minimum element calculation
- Maximum element calculation
- `for` loop
- `if` conditions
- Comparison operators (`<` and `>`)
- Variable initialization and assignment
- `ArrayList<Integer>`
- `new ArrayList<>()`
- `add()` method
- `return` statement

## Key Takeaway

The minimum and maximum elements of an array can be found efficiently without sorting the array.

By maintaining two variables and updating them during a single traversal, both values can be calculated in O(n) time and O(1) auxiliary space.

The final result is returned as an ArrayList containing the minimum element first and the maximum element second.
