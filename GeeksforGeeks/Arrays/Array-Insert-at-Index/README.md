# Array Insert at Index

**Platform:** GeeksforGeeks  
**Track:** Data Structures and Algorithms  
**Category:** Arrays, ArrayList  
**Difficulty:** Basic  
**Language:** Java  
**Problem:** [Array Insert at Index](https://www.geeksforgeeks.org/problems/array-insert-at-index/1)

---

## Problem Overview

Given an ArrayList `arr` (0-based indexing), an integer `index`, and an integer `val`, insert the value at the specified index.

The existing elements from that index onward should shift one position to the right.

## Examples

### Example 1

**Input:**
```text
arr = [1, 2, 3, 4, 5]
index = 5
val = 90
```

**Output:**
```text
[1, 2, 3, 4, 5, 90]
```

**Explanation:**

The value `90` is inserted at index 5, which is the end of the ArrayList.

### Example 2

**Input:**
```text
arr = [1, 2, 3, 4, 5]
index = 2
val = 90
```

**Output:**
```text
[1, 2, 90, 3, 4, 5]
```

**Explanation:**

The value `90` is inserted at index 2. The existing elements from that position shift one place to the right.

## Solution Approach

Java provides a built-in `add(index, value)` method in the ArrayList class.

Steps:

1. Receive the ArrayList, index, and value.
2. Call `arr.add(index, val)`.
3. Java inserts the value at the specified index.
4. The existing elements are automatically shifted to the right.

There is no need to manually shift the elements.

## Java Solution

```java
import java.util.*;

class Solution {
    public void insertAtIndex(ArrayList<Integer> arr, int index, int val) {

        arr.add(index, val);

    }
}
```

## Code Explanation

| Code | Purpose |
|---|---|
| `ArrayList<Integer>` | Stores integer elements |
| `arr` | Represents the input ArrayList |
| `index` | Specifies the insertion position |
| `val` | Represents the value to insert |
| `arr.add(index, val)` | Inserts the value at the specified index |

### Important ArrayList Methods

- `arr.size()` – Returns the number of elements.
- `arr.get(i)` – Retrieves an element at index `i`.
- `arr.set(i, value)` – Replaces an existing element.
- `arr.add(index, value)` – Inserts an element at a specified index.

## Dry Run

**Input:**

```text
arr = [1, 2, 3, 4, 5]
index = 2
val = 90
```

**Before insertion:**

```text
Index:   0  1  2  3  4
Array:  [1, 2, 3, 4, 5]
```

**Operation:**

```java
arr.add(2, 90);
```

**After insertion:**

```text
Index:   0  1  2   3  4  5
Array:  [1, 2, 90, 3, 4, 5]
```

**Final Output:**

```text
[1, 2, 90, 3, 4, 5]
```

## Complexity Analysis

**Time Complexity: O(n)**

Inserting an element at a particular index may require shifting the existing elements to the right.

**Auxiliary Space Complexity: O(1)**

The operation does not require an additional data structure for shifting elements. ArrayList may internally resize its storage when necessary.

## Concepts Learned

- Arrays
- ArrayList
- Zero-Based Indexing
- Insertion at a Specific Index
- Built-in Java Collection Methods
- Element Shifting
- Time and Space Complexity

## Key Takeaways

- ArrayList provides the `add(index, value)` method for inserting elements.
- Java automatically shifts existing elements when inserting at a specific index.
- Indexing in Java ArrayList starts from zero.
- Insertion at the end does not require shifting existing elements.
- Understanding built-in methods and their underlying operations is important for DSA.
