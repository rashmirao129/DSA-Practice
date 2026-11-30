
# Rotate Array by One

**Platform:** GeeksforGeeks  
**Problem Link:** [Rotate Array by One](https://www.geeksforgeeks.org/problems/cyclically-rotate-an-array-by-one2614/1)  
**Difficulty:** Basic  
**Topic:** Arrays  
**Language:** Java

---

## Problem Description

Given an integer array `arr[]`, rotate the array by one position in the clockwise direction.

During clockwise rotation:

- The last element moves to the first position.
- Every other element shifts one position to the right.

The original array must be modified directly.

## Examples

### Example 1

**Input:**

```text
arr[] = [1, 2, 3, 4, 5]
```

**Output:**

```text
[5, 1, 2, 3, 4]
```

**Explanation:**

The last element, `5`, moves to the first position. All remaining elements shift one position to the right.

### Example 2

**Input:**

```text
arr[] = [9, 8, 7, 6, 4, 2, 1, 3]
```

**Output:**

```text
[3, 9, 8, 7, 6, 4, 2, 1]
```

**Explanation:**

The last element, `3`, moves to the first position, and all other elements shift right by one position.

### Example 3

**Input:**

```text
arr[] = [10]
```

**Output:**

```text
[10]
```

**Explanation:**

The array contains only one element, so rotating it does not change the array.

## Approach: In-Place Array Rotation Using Element Shifting

The problem can be solved by storing the last element temporarily and shifting the remaining elements one position to the right.

The main idea is:

1. Store the last element in a temporary variable.
2. Traverse the array from right to left.
3. Copy each element into the next position.
4. Place the saved last element at index 0.

This approach modifies the original array without creating another array.

### Step 1: Store the Last Element

```java
int last = arr[arr.length - 1];
```

- `arr.length` returns the number of elements.
- `arr.length - 1` gives the last valid index.
- The last element is stored in the variable `last`.

### Step 2: Shift Elements to the Right

```java
for (int i = arr.length - 1; i > 0; i--) {
    arr[i] = arr[i - 1];
}
```

The loop starts from the last index and moves backward toward index 1.

Each element is copied into the position immediately after it.

Backward traversal prevents overwriting values that still need to be shifted.

### Step 3: Place the Last Element at the Beginning

```java
arr[0] = last;
```

The temporarily stored last element is placed at index 0.

The clockwise rotation is now complete.

## Java Solution

```java
class Solution {
    public void rotate(int[] arr) {

        int last = arr[arr.length - 1];

        for (int i = arr.length - 1; i > 0; i--) {
            arr[i] = arr[i - 1];
        }

        arr[0] = last;
    }
}
```

## Code Explanation

### 1. Method Declaration

```java
public void rotate(int[] arr)
```

- `public`: Makes the method accessible publicly.
- `void`: Indicates that the method does not return a value.
- `rotate`: Method name.
- `int[] arr`: Accepts an integer array as input.

The problem requires modifying the original array directly, so the method uses `void`.

### 2. Store the Last Element

```java
int last = arr[arr.length - 1];
```

Stores the last element before shifting begins.

For example:

```java
int[] arr = {1, 2, 3, 4, 5};
```

The last element is:

```java
last = 5;
```

This temporary variable preserves the value so that it is not lost during shifting.

### 3. Traverse the Array Backward

```java
for (int i = arr.length - 1; i > 0; i--)
```

- `int i = arr.length - 1`: Starts at the last index.
- `i > 0`: Continues until index 1.
- `i--`: Decreases the index by one after each iteration.

The loop moves backward because elements must shift toward higher indices.

### 4. Shift Elements

```java
arr[i] = arr[i - 1];
```

Copies the previous element into the current position.

For example:

```java
arr[4] = arr[3];
```

Copies the element at index 3 into index 4.

The same operation repeats until all elements have shifted right.

### 5. Place the Last Element at the Beginning

```java
arr[0] = last;
```

Places the saved last element at the first position.

This completes the clockwise rotation.

## Dry Run – Example 1

**Input:**

```text
arr[] = [1, 2, 3, 4, 5]
```

### Step 1: Store the Last Element

```java
int last = arr[arr.length - 1];
```

Therefore:

```text
last = 5
```

### Step 2: Shift Elements to the Right

The loop executes:

```java
for (int i = arr.length - 1; i > 0; i--) {
    arr[i] = arr[i - 1];
}
```

| Iteration | Index `i` | Operation | Array After Operation |
|---:|---:|---|---|
| Initial | - | Store last element | `[1, 2, 3, 4, 5]` |
| 1 | 4 | `arr[4] = arr[3]` | `[1, 2, 3, 4, 4]` |
| 2 | 3 | `arr[3] = arr[2]` | `[1, 2, 3, 3, 4]` |
| 3 | 2 | `arr[2] = arr[1]` | `[1, 2, 2, 3, 4]` |
| 4 | 1 | `arr[1] = arr[0]` | `[1, 1, 2, 3, 4]` |

### Step 3: Place the Last Element at Index 0

```java
arr[0] = last;
```

The saved value `5` is placed at the beginning.

**Final Output:**

```text
[5, 1, 2, 3, 4]
```

## Dry Run – Example 2

**Input:**

```text
arr[] = [9, 8, 7, 6, 4, 2, 1, 3]
```

The last element is stored:

```text
last = 3
```

After shifting all elements one position to the right:

```text
[9, 9, 8, 7, 6, 4, 2, 1]
```

Now place the saved value at the beginning:

```java
arr[0] = last;
```

**Final Output:**

```text
[3, 9, 8, 7, 6, 4, 2, 1]
```

## Dry Run – Example 3

**Input:**

```text
arr[] = [10]
```

The last element is:

```text
last = 10
```

The loop starts with:

```java
i = arr.length - 1;
```

Therefore:

```text
i = 0
```

The condition `i > 0` is false, so the loop does not execute.

Finally:

```java
arr[0] = last;
```

The array remains unchanged.

**Final Output:**

```text
[10]
```

## Complexity Analysis

Let `n` represent the number of elements in the array.

**Time Complexity: O(n)**

The algorithm traverses the array once, shifting each element one position to the right.

**Auxiliary Space Complexity: O(1)**

Only one temporary variable (`last`) and the loop variable (`i`) are used.

No additional array or collection is created.

## Edge Cases

- An array containing only one element.
- An array containing two elements.
- The last element is the largest element.
- The last element is the smallest element.
- An array containing identical elements.
- An array containing zeros.

## Key Concepts Learned

- Java Arrays
- Array indexing
- `arr.length`
- Accessing the last array element
- Temporary variables
- Array traversal
- Backward `for` loop
- Decrement operator (`--`)
- Array element assignment
- In-place array modification
- Clockwise rotation
- Time and space complexity

## Key Takeaway

A clockwise rotation by one position can be performed by saving the last element, shifting all remaining elements one position to the right, and placing the saved element at index 0.

Traversing backward prevents overwriting elements that still need to be copied.

This approach achieves O(n) time complexity and O(1) auxiliary space.
