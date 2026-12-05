
# Reverse Array in Groups

**Platform:** GeeksforGeeks\
**Track:** Data Structures and Algorithms\
**Category:** Arrays\
**Language:** Java\
**Difficulty:** Basic\
**Problem:** [Reverse Array in Groups](https://www.geeksforgeeks.org/problems/reverse-array-in-groups0255/1)

## Problem Overview

Given an integer array `arr[]` and an integer `k`, reverse every consecutive group of `k` elements.

If fewer than `k` elements remain at the end of the array, reverse all the remaining elements.

The original array must be modified directly.

## Examples

### Example 1

**Input:**

```text
arr = [1, 2, 3, 4, 5]
k = 3
```

**Output:**

```text
[3, 2, 1, 5, 4]
```

**Explanation:**

The first group `[1, 2, 3]` is reversed to `[3, 2, 1]`.

The remaining group `[4, 5]` is reversed to `[5, 4]`.

### Example 2

**Input:**

```text
arr = [5, 6, 8, 9]
k = 5
```

**Output:**

```text
[9, 8, 6, 5]
```

**Explanation:**

Since `k` is greater than the number of elements in the array, the entire array is reversed.

## Solution Approach

The problem can be solved efficiently using the Two Pointers technique.

1. Find the array length using `arr.length`.
2. Use a `for` loop to identify the starting index of each group.
3. Initialize `left` with the starting index of the current group.
4. Calculate `right` using `Math.min(start + k - 1, n - 1)` to avoid accessing an invalid index.
5. Use a `while` loop to reverse the current group.
6. Swap the elements at `left` and `right` using a temporary variable.
7. Move `left` forward and `right` backward.
8. Repeat the process until all groups have been reversed.

## Java Solution

```java
class Solution {
    public void reverseInGroups(int[] arr, int k) {

        int n = arr.length;

        for (int start = 0; start < n; start += k) {

            int left = start;
            int right = Math.min(start + k - 1, n - 1);

            while (left < right) {

                int temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;

                left++;
                right--;
            }
        }
    }
}
```

## Understanding the Important Concepts

### 1. Array Length

```java
int n = arr.length;
```

The `length` property returns the total number of elements in an array.

For example:

```java
int[] arr = {1, 2, 3, 4, 5};
```

The array length is `5`.

### 2. Processing Groups Using a For Loop

```java
for (int start = 0; start < n; start += k)
```

The outer loop identifies the starting position of each group.

The variable `start` increases by `k` after every iteration.

For example, when `n = 5` and `k = 3`, the starting indexes are:

- First group: `start = 0`
- Second group: `start = 3`

This allows the algorithm to process consecutive groups without overlapping them.

### 3. Understanding the Two Pointers Technique

The Two Pointers technique uses two variables to access elements from different positions in an array.

In this problem:

```java
int left = start;
int right = Math.min(start + k - 1, n - 1);
```

- `left` represents the beginning of the current group.
- `right` represents the end of the current group.

The two pointers move towards each other while reversing the elements.

### 4. Calculating the Right Boundary Using Math.min()

```java
int right = Math.min(start + k - 1, n - 1);
```

The expression `start + k - 1` calculates the expected last index of the group.

The expression `n - 1` represents the last valid index of the entire array.

`Math.min()` returns the smaller of these two values.

This ensures that the algorithm does not attempt to access an index outside the array.

For example:

```text
n = 5
k = 3
start = 3
```

Calculation:

```java
Math.min(3 + 3 - 1, 5 - 1)
```

Result:

```text
right = 4
```

This correctly identifies the last two remaining elements.

### 5. Reversing Elements Using a While Loop

```java
while (left < right)
```

The loop continues as long as the left pointer is before the right pointer.

During each iteration, the elements at the two positions are swapped.

```java
int temp = arr[left];
arr[left] = arr[right];
arr[right] = temp;
```

The temporary variable stores the left element so that it is not lost during the swap.

After each swap:

```java
left++;
right--;
```

The left pointer moves forward, and the right pointer moves backward.

The loop stops when the pointers meet or cross each other.

### 6. Understanding In-Place Array Modification

The method modifies the original array directly.

It does not create another array to store the reversed elements.

This approach reduces additional memory usage and achieves O(1) auxiliary space complexity.

### 7. Understanding the Void Return Type

```java
public void reverseInGroups(int[] arr, int k)
```

The return type is `void`, which means the method does not return a value.

This is appropriate because the method modifies the original array directly.

After calling the method, the updated array contains the reversed groups.

## Dry Run

### Input

```text
arr = [1, 2, 3, 4, 5]
k = 3
```

Initial values:

- `n = 5`
- `k = 3`

### First Group

```text
start = 0
left = 0
right = 2
```

The first group is:

```text
[1, 2, 3]
```

Swap the first and last elements:

```text
[3, 2, 1, 4, 5]
```

The pointers meet, so the first group is complete.

### Second Group

```text
start = 3
left = 3
right = 4
```

The remaining group is:

```text
[4, 5]
```

Swap the elements:

```text
[3, 2, 1, 5, 4]
```

The pointers cross, so the second group is complete.

### Final Output

```text
[3, 2, 1, 5, 4]
```

## Complexity Analysis

**Time Complexity: O(n)**

Each element is processed a constant number of times.

The algorithm traverses the array group by group and performs swaps within each group.

Therefore, the overall time complexity is O(n).

**Auxiliary Space Complexity: O(1)**

The algorithm uses only a fixed number of additional variables.

No additional array or collection is created.

The original array is modified directly.

## Concepts Learned

- Arrays
- Array traversal
- Reversing array elements
- Reversing consecutive groups
- Two Pointers technique
- `for` loops
- `while` loops
- Swapping elements using a temporary variable
- `Math.min()` method
- In-place array modification
- Void return type
- Time and auxiliary space complexity

## Key Takeaway

An array can be reversed in consecutive groups using the Two Pointers technique.

The outer `for` loop identifies each group, while the inner `while` loop reverses the elements within that group.

Using `Math.min()` ensures that the final group is handled correctly even when it contains fewer than `k` elements.

By modifying the original array directly, the solution achieves O(n) time complexity and O(1) auxiliary space complexity.
